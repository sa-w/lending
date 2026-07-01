package com.lending.application.modules.loanManagement;

import com.lending.application.modules.product.FeeType;
import com.lending.application.modules.product.LoanProductEntity;
import com.lending.application.modules.product.TenureType;

import java.time.LocalDate;

public final class LoanCalculationHelper {

    private LoanCalculationHelper() {
    }

    public static double calculateServiceFee(LoanProductEntity product, double principal) {
        if (product.getServiceFeeType() == FeeType.PERCENTAGE) {
            return principal * (product.getServiceFeeValue() / 100.0);
        }
        return product.getServiceFeeValue();
    }

    public static LocalDate calculateDueDate(LocalDate startDate, LoanProductEntity product) {
        if (product.getTenureType() == TenureType.MONTHS) {
            return startDate.plusMonths(product.getTenureValue());
        }
        return startDate.plusDays(product.getTenureValue());
    }
}

