package br.com.zenon.fraud.dto;

import java.math.BigDecimal;

public record Transaction(
        int step,
        TrnsactionType type,
        BigDecimal amount,
        Customer customerOrig,
        Customer customerDest,
        boolean isFraud,
        boolean isFlaggedFraud
) {

    public Transaction {
        if (step <= 0) throw new IllegalArgumentException(String.format("Steps must be positive: %s", step));
    }
}
