package com.lending.application.modules.loanManagement;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class RepaymentRequest {

    @NotNull
    private Long loanId;

    @NotNull
    private Double amount;
}

