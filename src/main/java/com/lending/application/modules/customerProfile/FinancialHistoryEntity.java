package com.lending.application.modules.customerProfile;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Table(name = "FINANCIAL_HISTORY")
@Data
public class FinancialHistoryEntity {

    @Id
    @Column(name = "ID")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "CUSTOMER_ID")
    private Long customerId;

    @Column(name = "LOAN_ID")
    private Long loanId;

    @Column(name = "AMOUNT_BORROWED")
    private Double amountBorrowed;

    @Column(name = "AMOUNT_REPAID")
    private Double amountRepaid;

    @Column(name = "BORROW_DATE")
    private LocalDate borrowDate;

    @Column(name = "REPAYMENT_DATE")
    private LocalDate repaymentDate;

    @Column(name = "PAYMENT_STATUS")
    private String paymentStatus;

}
