package com.lending.application.modules.loanManagement;

import com.lending.application.ApiResponse;
import com.lending.application.modules.customerProfile.CustomersEntity;
import com.lending.application.modules.customerProfile.CustomersRepository;
import com.lending.application.modules.customerProfile.FinancialHistoryEntity;
import com.lending.application.modules.customerProfile.FinancialHistoryRepository;
import com.lending.application.modules.notification.NotificationService;
import com.lending.application.modules.product.LoanProductEntity;
import com.lending.application.modules.product.LoanProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class LoanServiceImplementation implements LoanService {

    private final LoanRepository loanRepository;
    private final LoanProductRepository loanProductRepository;
    private final CustomersRepository customersRepository;
    private final FinancialHistoryRepository financialHistoryRepository;
    private final NotificationService notificationService;

    @Override
    public ApiResponse<LoanResponse> createLoan(CreateLoanRequest request) {
        CustomersEntity customer = customersRepository.findById(request.getCustomerId()).orElse(null);
        if (customer == null) {
            return fail("Customer not found");
        }

        LoanProductEntity product = loanProductRepository.findById(request.getProductId()).orElse(null);
        if (product == null) {
            return fail("Product not found");
        }

        if (request.getPrincipalAmount() > customer.getLoanLimit()) {
            return fail("Requested amount exceeds customer loan limit");
        }

        LoanEntity loan = new LoanEntity();
        loan.setCustomerId(request.getCustomerId());
        loan.setProductId(request.getProductId());
        loan.setPrincipalAmount(request.getPrincipalAmount());
        loan.setStructureType(request.getStructureType());
        loan.setBillingCycleType(request.getBillingCycleType());
        loan.setState(LoanState.OPEN);
        loan.setDisbursedAt(LocalDateTime.now());
        loan.setAccruedLateFee(0.0);

        double serviceFee = LoanCalculationHelper.calculateServiceFee(product, request.getPrincipalAmount());
        loan.setOutstandingAmount(request.getPrincipalAmount() + serviceFee);

        LocalDate dueDate = LoanCalculationHelper.calculateDueDate(LocalDate.now(), product);
        if (request.getBillingCycleType() == BillingCycleType.CONSOLIDATED && request.getConsolidatedDueDay() != null) {
            LocalDate nextMonth = LocalDate.now().plusMonths(1);
            int dueDay = Math.min(request.getConsolidatedDueDay(), nextMonth.lengthOfMonth());
            dueDate = LocalDate.of(nextMonth.getYear(), nextMonth.getMonth(), dueDay);
        }
        loan.setDueDate(dueDate);

        LoanEntity saved = loanRepository.save(loan);

        FinancialHistoryEntity history = new FinancialHistoryEntity();
        history.setCustomerId(saved.getCustomerId());
        history.setLoanId(saved.getId());
        history.setAmountBorrowed(saved.getPrincipalAmount());
        history.setAmountRepaid(0.0);
        history.setBorrowDate(LocalDate.now());
        history.setPaymentStatus(saved.getState().name());
        financialHistoryRepository.save(history);

        notificationService.notifyEvent(
                saved.getCustomerId(),
                saved.getId(),
                "LOAN_CREATED",
                "Your loan has been disbursed and is now active."
        );

        return ok("Loan created", toResponse(saved));
    }

    @Override
    public ApiResponse<LoanResponse> repayLoan(RepaymentRequest request) {
        LoanEntity loan = loanRepository.findById(request.getLoanId()).orElse(null);
        if (loan == null) {
            return fail("Loan not found");
        }

        if (loan.getState() == LoanState.CLOSED || loan.getState() == LoanState.CANCELLED || loan.getState() == LoanState.WRITTEN_OFF) {
            return fail("Loan is not repayable in current state");
        }

        double outstanding = Math.max(0.0, loan.getOutstandingAmount() - request.getAmount());
        loan.setOutstandingAmount(outstanding);

        if (outstanding == 0.0) {
            loan.setState(LoanState.CLOSED);
            loan.setClosedAt(LocalDateTime.now());
        }

        LoanEntity saved = loanRepository.save(loan);

        financialHistoryRepository.findTopByLoanIdOrderByIdDesc(saved.getId()).ifPresent(history -> {
            history.setAmountRepaid((history.getAmountRepaid() == null ? 0.0 : history.getAmountRepaid()) + request.getAmount());
            history.setRepaymentDate(LocalDate.now());
            history.setPaymentStatus(saved.getState().name());
            financialHistoryRepository.save(history);
        });

        notificationService.notifyEvent(
                saved.getCustomerId(),
                saved.getId(),
                "REPAYMENT_RECEIVED",
                "Repayment received for loan #" + saved.getId()
        );

        return ok("Repayment processed", toResponse(saved));
    }

    @Override
    public ApiResponse<LoanResponse> getLoan(Long id) {
        return loanRepository.findById(id)
                .map(loan -> ok("Loan found", toResponse(loan)))
                .orElseGet(() -> fail("Loan not found"));
    }

    @Override
    public ApiResponse<List<LoanResponse>> listLoans() {
        List<LoanResponse> data = loanRepository.findAll().stream().map(this::toResponse).toList();
        ApiResponse<List<LoanResponse>> response = new ApiResponse<>();
        response.setStatus(true);
        response.setMessage("Loans found");
        response.setData(data);
        return response;
    }

    @Override
    public ApiResponse<List<LoanResponse>> listCustomerLoans(Long customerId) {
        List<LoanResponse> data = loanRepository.findByCustomerId(customerId).stream().map(this::toResponse).toList();
        ApiResponse<List<LoanResponse>> response = new ApiResponse<>();
        response.setStatus(true);
        response.setMessage("Customer loans found");
        response.setData(data);
        return response;
    }

    private LoanResponse toResponse(LoanEntity entity) {
        return LoanResponse.builder()
                .id(entity.getId())
                .customerId(entity.getCustomerId())
                .productId(entity.getProductId())
                .principalAmount(entity.getPrincipalAmount())
                .outstandingAmount(entity.getOutstandingAmount())
                .accruedLateFee(entity.getAccruedLateFee())
                .structureType(entity.getStructureType())
                .billingCycleType(entity.getBillingCycleType())
                .dueDate(entity.getDueDate())
                .state(entity.getState())
                .build();
    }

    private ApiResponse<LoanResponse> ok(String message, LoanResponse payload) {
        ApiResponse<LoanResponse> response = new ApiResponse<>();
        response.setStatus(true);
        response.setMessage(message);
        response.setData(payload);
        return response;
    }

    private ApiResponse<LoanResponse> fail(String message) {
        ApiResponse<LoanResponse> response = new ApiResponse<>();
        response.setStatus(false);
        response.setMessage(message);
        response.setData(null);
        return response;
    }
}

