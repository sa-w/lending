package com.lending.application.modules.loanManagement;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;

@Data
@Builder
public class LoanResponse {
    private Long id;
    private Long customerId;
    private Long productId;
    private Double principalAmount;
    private Double outstandingAmount;
    private Double accruedLateFee;
    private LoanStructureType structureType;
    private BillingCycleType billingCycleType;
    private LocalDate dueDate;
    private LoanState state;
}

