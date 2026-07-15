package br.com.zenon.fraud.ingest;

import br.com.zenon.fraud.dto.Customer;
import br.com.zenon.fraud.dto.Transaction;
import br.com.zenon.fraud.dto.TrnsactionType;

import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Optional;

public class TransactionIngestor {

    public static final int DATA_LIMIT_SIZE = 100_000;

    public List<Transaction> ingest(String fileName) {
        Path path = Path.of(fileName);
        try {
            List<String> lines = Files.readAllLines(path);
            return lines.stream()
                    .skip(1)
                    .limit(DATA_LIMIT_SIZE)
                    .map(this::parseTransaction)
                    .filter(Optional::isPresent)
                    .map(Optional::get)
                    .toList();
        } catch (Exception e) {
            throw new RuntimeException(String.format("Erro ao coletar dados do arquivo: %s", e.getMessage()));
        }
    }

    private Optional<Transaction> parseTransaction(String line) {
        try {
            String[] chunk = line.split(",");
            int step = Integer.parseInt(chunk[0]);
            TrnsactionType type = TrnsactionType.valueOf(chunk[1]);
            if (chunk[2] == null || chunk[2].trim().isEmpty()) throw new IllegalArgumentException("O valor de amount deve ser positivo ou zero");
            BigDecimal amount = new BigDecimal(chunk[2]);
            var origin = new Customer(chunk[3], new BigDecimal(chunk[4]), new BigDecimal(chunk[5]));
            var recipient = new Customer(chunk[6], new BigDecimal(chunk[7]), new BigDecimal(chunk[8]));
            boolean isFraud = "1".equals(chunk[9]);
            boolean isFlaggedFraud = "0".equals(chunk[10]);

            return Optional.of(new Transaction(step, type, amount, origin, recipient, isFraud, isFlaggedFraud));
        } catch (IllegalArgumentException e) {
            System.err.println("Erro: " + line + " | " + e);
            return Optional.empty();
        }
    }
}
