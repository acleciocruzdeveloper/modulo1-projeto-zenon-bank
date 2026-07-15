package br.com.zenon.fraud.utils;

import br.com.zenon.fraud.dto.Transaction;
import br.com.zenon.fraud.dto.TrnsactionType;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class FraudAnalyzer {

    private final List<Transaction> transactions;

    public FraudAnalyzer(List<Transaction> transactions) {
        this.transactions = transactions;
    }

    public void countFrauds() {
        long count = transactions.stream()
                .filter(Transaction::isFraud)
                .count();
        IO.println("1. Total de Fraudes: " + count);
    }

    public void returnsHigherValueFrauds() {
        IO.println("2. Top 3 Fraudes de Maior Valor:");
        transactions.stream()
                .filter(Transaction::isFraud)
                .map(Transaction::amount)
                .sorted(Comparator.reverseOrder())
                .limit(3)
                .forEach(a -> IO.println("%.2f".formatted(a)));
    }

    public void returnsNamesCustomerOrigWithFrauds(int limit) {
        IO.println("3. Clientes Suspeitos:");
        transactions.stream()
                .filter(Transaction::isFraud)
                .sorted(Comparator.comparing(Transaction::amount).reversed())
                .limit(limit)
                .map(t -> t.customerOrig().name())
                .distinct()
                .forEach(IO::println);
    }

    public void calcTotalFraudsLost() {
        var totalAmountFraud = transactions.stream()
                .filter(Transaction::isFraud)
                .map(Transaction::amount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        IO.println(String.format("4. Prejuízo total de Fraudes: %s", totalAmountFraud));
    }

    public void countTotalTypeFrauds() {
        Map<TrnsactionType, Long> fraudType = transactions.stream()
                .filter(Transaction::isFraud)
                .collect(Collectors.groupingBy(Transaction::type, Collectors.counting()));

        IO.println("5. Total de Fraudes por tipo:");
        fraudType.forEach((t, c) -> IO.println("- %s: %d".formatted(t, c)));
    }
}
