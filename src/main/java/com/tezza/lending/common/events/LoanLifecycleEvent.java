package com.tezza.lending.common.events;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.Map;
import java.util.UUID;

public record LoanLifecycleEvent(
        String eventId,
        LoanEventType eventType,
        Instant occurredAt,
        UUID loanId,
        String loanReference,
        UUID customerId,
        UUID productId,
        String customerName,
        String customerEmail,
        String customerPhone,
        BigDecimal amount,
        LocalDate dueDate,
        Map<String, String> attributes
) {
    public static LoanLifecycleEvent of(
            LoanEventType type,
            UUID loanId,
            String loanReference,
            UUID customerId,
            UUID productId,
            String customerName,
            String customerEmail,
            String customerPhone,
            BigDecimal amount,
            LocalDate dueDate,
            Map<String, String> attributes
    ) {
        return new LoanLifecycleEvent(
                UUID.randomUUID().toString(),
                type,
                Instant.now(),
                loanId,
                loanReference,
                customerId,
                productId,
                customerName,
                customerEmail,
                customerPhone,
                amount,
                dueDate,
                attributes == null ? Map.of() : Map.copyOf(attributes)
        );
    }
}