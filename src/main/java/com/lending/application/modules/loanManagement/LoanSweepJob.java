package com.lending.application.modules.loanManagement;

import com.lending.application.modules.notification.NotificationService;
import com.lending.application.modules.product.LoanProductEntity;
import com.lending.application.modules.product.LoanProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Component
public class LoanSweepJob {

    private final LoanRepository loanRepository;
    private final LoanProductRepository loanProductRepository;
    private final NotificationService notificationService;

    public LoanSweepJob(LoanRepository loanRepository, LoanProductRepository loanProductRepository, NotificationService notificationService) {
        this.loanRepository = loanRepository;
        this.loanProductRepository = loanProductRepository;
        this.notificationService = notificationService;
    }

    @Scheduled(cron = "0 */2 * * * *")
    public void sweepOverdueLoans() {
        List<LoanEntity> openOverdueLoans = loanRepository.findByStateAndDueDateBefore(LoanState.OPEN, LocalDate.now());

        for (LoanEntity loan : openOverdueLoans) {
            LoanProductEntity product = loanProductRepository.findById(loan.getProductId()).orElse(null);
            if (product == null) {
                continue;
            }

            long overdueDays = ChronoUnit.DAYS.between(loan.getDueDate(), LocalDate.now());
            if (overdueDays < product.getLateFeeTriggerDays()) {
                continue;
            }

            double additionalFee = (product.getLateFeeAmount() == null ? 0.0 : product.getLateFeeAmount())
                    + (product.getDailyFee() == null ? 0.0 : product.getDailyFee());

            loan.setState(LoanState.OVERDUE);
            loan.setAccruedLateFee((loan.getAccruedLateFee() == null ? 0.0 : loan.getAccruedLateFee()) + additionalFee);
            loan.setOutstandingAmount((loan.getOutstandingAmount() == null ? 0.0 : loan.getOutstandingAmount()) + additionalFee);
            loanRepository.save(loan);

            notificationService.notifyEvent(
                    loan.getCustomerId(),
                    loan.getId(),
                    "LOAN_OVERDUE",
                    "Loan #" + loan.getId() + " is overdue. Late fee has been applied."
            );
        }
    }
}

