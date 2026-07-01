package com.lending.application.modules.loanManagement;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CreateLoanRequest {

    @NotNull
    private Long customerId;

    @NotNull
    private Long productId;

    @NotNull
    private Double principalAmount;

    @NotNull
    private LoanStructureType structureType;

    @NotNull
    private BillingCycleType billingCycleType;

    private Integer consolidatedDueDay;
}

