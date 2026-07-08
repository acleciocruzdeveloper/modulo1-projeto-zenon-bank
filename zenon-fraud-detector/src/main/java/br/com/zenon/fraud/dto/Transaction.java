package br.com.zenon.fraud.dto;

import java.math.BigDecimal;

public record Transaction (
        int step,
        TrnsactionType type,
        BigDecimal amount,
        Customer customerOrig,
        Customer customerDest,
        boolean isFraud,
        boolean isFlaggedFraud
) {
}
