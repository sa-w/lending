package com.lending.application.modules.loanManagement;

import com.lending.application.ApiResponse;

import java.util.List;

public interface LoanService {
    ApiResponse<LoanResponse> createLoan(CreateLoanRequest request);
    ApiResponse<LoanResponse> repayLoan(RepaymentRequest request);
    ApiResponse<LoanResponse> getLoan(Long id);
    ApiResponse<List<LoanResponse>> listLoans();
    ApiResponse<List<LoanResponse>> listCustomerLoans(Long customerId);
}

