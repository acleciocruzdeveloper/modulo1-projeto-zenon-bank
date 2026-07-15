package br.com.zenon.fraud.repository;

import br.com.zenon.fraud.dto.Transaction;

import java.util.Optional;

public interface TransactionRepository {

    Optional<Transaction> findByOrigName(String n);

}
