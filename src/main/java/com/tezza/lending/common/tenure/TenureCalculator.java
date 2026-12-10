package com.tezza.lending.common.tenure;

import java.time.LocalDate;

/**
 * Calendar-aware tenure end date and installment due dates.
 */
public final class TenureCalculator {

    private TenureCalculator() {
    }

    public static LocalDate addTenure(LocalDate start, int value, TenureUnit unit) {
        return switch (unit) {
            case DAYS -> start.plusDays(value);
            case MONTHS -> start.plusMonths(value);
        };
    }

    public static LocalDate installmentDueDate(LocalDate disbursementDate, int installmentNumber, int totalInstallments, int tenureValue, TenureUnit unit) {
        if (unit == TenureUnit.DAYS) {
            long daysPer = Math.max(1, tenureValue / (long) totalInstallments);
            return disbursementDate.plusDays(daysPer * installmentNumber);
        }
        long monthsPer = Math.max(1, tenureValue / (long) totalInstallments);
        return disbursementDate.plusMonths(monthsPer * installmentNumber);
    }
}