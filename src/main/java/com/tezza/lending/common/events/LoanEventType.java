package com.tezza.lending.common.events;

public enum LoanEventType {
    LOAN_CREATED,
    LOAN_APPROVED,
    LOAN_DISBURSED,
    REPAYMENT_DUE,
    REPAYMENT_REMINDER,
    REPAYMENT_RECEIVED,
    LOAN_OVERDUE,
    LATE_FEE_APPLIED,
    LOAN_CLOSED,
    LOAN_CANCELLED
}