package com.lending.application.modules.loanManagement;

import com.lending.application.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/loans")
@Tag(name = "Loan Management")
@SecurityRequirement(name = "bearerAuth")
public class LoanController {

    private final LoanService loanService;

    public LoanController(LoanService loanService) {
        this.loanService = loanService;
    }

    @PostMapping
    public ApiResponse<LoanResponse> createLoan(@Valid @RequestBody CreateLoanRequest request) {
        return loanService.createLoan(request);
    }

    @PostMapping("/repay")
    public ApiResponse<LoanResponse> repayLoan(@Valid @RequestBody RepaymentRequest request) {
        return loanService.repayLoan(request);
    }

    @GetMapping("/{id}")
    public ApiResponse<LoanResponse> getLoan(@PathVariable Long id) {
        return loanService.getLoan(id);
    }

    @GetMapping
    public ApiResponse<List<LoanResponse>> listLoans() {
        return loanService.listLoans();
    }

    @GetMapping("/customer/{customerId}")
    public ApiResponse<List<LoanResponse>> listCustomerLoans(@PathVariable Long customerId) {
        return loanService.listCustomerLoans(customerId);
    }
}

