package com.lending.application.modules.product;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class LoanProductResponse {
    private Long id;
    private String name;
    private Integer tenureValue;
    private TenureType tenureType;
    private FeeType serviceFeeType;
    private Double serviceFeeValue;
    private Double dailyFee;
    private Double lateFeeAmount;
    private Integer lateFeeTriggerDays;
}

