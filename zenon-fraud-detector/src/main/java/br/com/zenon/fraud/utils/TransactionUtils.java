package br.com.zenon.fraud.utils;

import br.com.zenon.fraud.dto.Transaction;
import br.com.zenon.fraud.repository.TransactionRepository;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

public class TransactionUtils implements TransactionRepository {

    private final Map<String, Transaction> transactions;

    public TransactionUtils(List<Transaction> transactions) {
        this.transactions = transactions
                .stream()
                .collect(Collectors.toMap(t -> t.customerOrig().name(), Function.identity()));
    }

    @Override
    public Optional<Transaction> findByOrigName(String n) {
        return Optional.ofNullable(transactions.get(n));
    }
}
