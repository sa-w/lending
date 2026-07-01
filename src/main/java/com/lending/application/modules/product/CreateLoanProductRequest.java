package com.lending.application.modules.product;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CreateLoanProductRequest {

    @NotBlank
    private String name;

    @NotNull
    @Min(1)
    private Integer tenureValue;

    @NotNull
    private TenureType tenureType;

    @NotNull
    private FeeType serviceFeeType;

    @NotNull
    private Double serviceFeeValue;

    @NotNull
    private Double dailyFee;

    @NotNull
    private Double lateFeeAmount;

    @NotNull
    @Min(0)
    private Integer lateFeeTriggerDays;
}

