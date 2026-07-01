package com.lending.application.modules.loanManagement;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "LOANS")
@Data
@Getter
public class LoanEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "CUSTOMER_ID")
    private Long customerId;

    @Column(name = "PRODUCT_ID")
    private Long productId;

    @Column(name = "PRINCIPAL_AMOUNT")
    private Double principalAmount;

    @Enumerated(EnumType.STRING)
    @Column(name = "STRUCTURE_TYPE")
    private LoanStructureType structureType;

    @Enumerated(EnumType.STRING)
    @Column(name = "BILLING_CYCLE_TYPE")
    private BillingCycleType billingCycleType;

    @Column(name = "DUE_DATE")
    private LocalDate dueDate;

    @Enumerated(EnumType.STRING)
    @Column(name = "STATE")
    private LoanState state;

    @Column(name = "OUTSTANDING_AMOUNT")
    private Double outstandingAmount;

    @Column(name = "ACCRUED_LATE_FEE")
    private Double accruedLateFee;

    @Column(name = "DISBURSED_AT")
    private LocalDateTime disbursedAt;

    @Column(name = "CLOSED_AT")
    private LocalDateTime closedAt;
}

