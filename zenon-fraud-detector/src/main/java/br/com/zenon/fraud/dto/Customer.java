package br.com.zenon.fraud.dto;

import java.math.BigDecimal;

public record Customer(
        String name,
        BigDecimal oldBalance,
        BigDecimal newBalance
) {

    public Customer {
        if (name.trim().isEmpty()) throw new IllegalArgumentException(String.format("Customer name cannot be empty %s", name));
        if (oldBalance.signum() < 0) throw new IllegalArgumentException(String.format("Old balance cannot be negative %s", oldBalance));
        if (newBalance.signum() < 0) throw new IllegalArgumentException(String.format("New balance cannot be negative %s", newBalance));
    }
}
