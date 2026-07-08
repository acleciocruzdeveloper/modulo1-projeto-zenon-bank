package br.com.zenon.fraud.ingest;

import br.com.zenon.fraud.dto.Customer;
import br.com.zenon.fraud.dto.TrnsactionType;
import br.com.zenon.fraud.dto.Transaction;

import java.io.FileInputStream;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class TransactionIngestor {

    public List<Transaction> ingest(String fileName) {
        Path path = Path.of(fileName);
        try {
            List<String> lines = Files.readAllLines(path);
            return lines.stream()
                    .skip(1)
                    .limit(1000)
                    .map(this::parseTransaction)
                    .toList();
        } catch (Exception e) {
            throw new RuntimeException(String.format("Erro ao coletar dados do arquivo: %s", e.getMessage()));
        }
    }

    public List<Transaction> ingestOld(String fileName) {
        ArrayList<Transaction> transactions = new ArrayList<>();

        try (FileInputStream fis = new FileInputStream(fileName)) {
            Scanner sc = new Scanner(fis);
            int lineCounter = 0;

            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                lineCounter++;
                if (lineCounter == 1) {
                    continue;
                }
                if (lineCounter > 1001) {
                    break;
                }
                transactions.add(parseTransaction(line));
            }
        } catch (Exception e) {
            throw new RuntimeException(String.format("Erro ao ler o arquivo %s", fileName), e);
        }
        return transactions;
    }

    private Transaction parseTransaction(String line) {
        String[] chunk = line.split(",");
        int step = Integer.parseInt(chunk[0]);
        TrnsactionType type = TrnsactionType.valueOf(chunk[1]);
        BigDecimal amount = new BigDecimal(chunk[2]);
        var origin = new Customer(chunk[3], new BigDecimal(chunk[4]), new BigDecimal(chunk[5]));
        var recipient = new Customer(chunk[6], new BigDecimal(chunk[7]), new BigDecimal(chunk[8]));
        boolean isFraud = "1".equals(chunk[9]);
        boolean isFlaggedFraud = "0".equals(chunk[10]);

        return new Transaction(step, type, amount, origin, recipient, isFraud, isFlaggedFraud);
    }
}
