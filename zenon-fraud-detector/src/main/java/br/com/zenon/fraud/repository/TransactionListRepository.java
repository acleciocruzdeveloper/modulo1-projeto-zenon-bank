package br.com.zenon.fraud.repository;

import br.com.zenon.fraud.dto.Transaction;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

public class TransactionListRepository implements TransactionRepository {

    private final List<Transaction> transactions;

    public TransactionListRepository(List<Transaction> transactions) {
        Objects.requireNonNull(transactions);
        this.transactions = transactions;
    }

    @Override
    public Optional<Transaction> findByOrigName(String n) {
        return transactions.stream()
                .filter(transaction -> transaction.customerOrig().name().equals(n))
                .findFirst();
    }

}
