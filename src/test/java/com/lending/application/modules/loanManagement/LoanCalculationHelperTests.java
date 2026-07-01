package com.lending.application.modules.loanManagement;

import com.lending.application.modules.product.FeeType;
import com.lending.application.modules.product.LoanProductEntity;
import com.lending.application.modules.product.TenureType;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

class LoanCalculationHelperTests {

    @Test
    void shouldCalculatePercentageServiceFee() {
        LoanProductEntity product = new LoanProductEntity();
        product.setServiceFeeType(FeeType.PERCENTAGE);
        product.setServiceFeeValue(2.5);

        double fee = LoanCalculationHelper.calculateServiceFee(product, 1000.0);

        Assertions.assertEquals(25.0, fee);
    }

    @Test
    void shouldCalculateDueDateByMonths() {
        LoanProductEntity product = new LoanProductEntity();
        product.setTenureType(TenureType.MONTHS);
        product.setTenureValue(2);

        LocalDate dueDate = LoanCalculationHelper.calculateDueDate(LocalDate.of(2026, 1, 10), product);

        Assertions.assertEquals(LocalDate.of(2026, 3, 10), dueDate);
    }
}

