package com.lending.application.modules.product;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "LOAN_PRODUCTS")
@Data
public class LoanProductEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "NAME", unique = true)
    private String name;

    @Column(name = "TENURE_VALUE")
    private Integer tenureValue;

    @Enumerated(EnumType.STRING)
    @Column(name = "TENURE_TYPE")
    private TenureType tenureType;

    @Enumerated(EnumType.STRING)
    @Column(name = "SERVICE_FEE_TYPE")
    private FeeType serviceFeeType;

    @Column(name = "SERVICE_FEE_VALUE")
    private Double serviceFeeValue;

    @Column(name = "DAILY_FEE")
    private Double dailyFee;

    @Column(name = "LATE_FEE_AMOUNT")
    private Double lateFeeAmount;

    @Column(name = "LATE_FEE_TRIGGER_DAYS")
    private Integer lateFeeTriggerDays;
}

