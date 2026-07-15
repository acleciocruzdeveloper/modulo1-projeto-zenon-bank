import br.com.zenon.fraud.dto.Customer;
import br.com.zenon.fraud.dto.Transaction;
import br.com.zenon.fraud.dto.TrnsactionType;
import br.com.zenon.fraud.ingest.TransactionIngestor;
import br.com.zenon.fraud.repository.TransactionListRepository;
import br.com.zenon.fraud.repository.TransactionRepository;
import br.com.zenon.fraud.utils.FraudAnalyzer;
import br.com.zenon.fraud.utils.TransactionUtils;

void main() {

    Customer customerOrg = new Customer("C1231006815", new BigDecimal("170136.00"),
            new BigDecimal("160296.36"));
    Customer customerDest = new Customer("M1979787155", new BigDecimal("00.00"),
            new BigDecimal("00.00"));

    Customer customerOrigTransaction2 = new Customer("C1280323807", new BigDecimal("850002.52"),
            new BigDecimal("00.00"));
    Customer customerDestTransaction2 = new Customer("C873221189", new BigDecimal("6510099.11"),
            new BigDecimal("7360101.63"));

    Transaction transaction1 = new Transaction(
            1,
            TrnsactionType.PAYMENT,
            new BigDecimal("9839.64"),
            customerOrg,
            customerDest,
            false,
            false);

    Transaction transaction2 = new Transaction(
            743,
            TrnsactionType.CASH_OUT,
            new BigDecimal("850002.52"),
            customerOrigTransaction2,
            customerDestTransaction2,
            true,
            false);
    IO.println(transaction1.toString());
    IO.println(transaction2.toString());

    IO.println("----------------------------------------------------------------------------------------");

    TransactionIngestor ingestor = new TransactionIngestor();
    List<Transaction> transactions = ingestor.ingest("data/dados.csv");

    IO.println("Quantidade de dados dentro de ingest: " + transactions.size());

    IO.println("-----------------------------------ANALISADOR DE FRAUDES---------------------------------------");
    FraudAnalyzer fraudAnalyzer = new FraudAnalyzer(transactions);

    fraudAnalyzer.countFrauds();

    fraudAnalyzer.returnsHigherValueFrauds();

    fraudAnalyzer.returnsNamesCustomerOrigWithFrauds(5);

    fraudAnalyzer.calcTotalFraudsLost();

    fraudAnalyzer.countTotalTypeFrauds();

    IO.println("-----------------------------------BENCHMARK---------------------------------------");

    TransactionRepository repository;
    repository = new TransactionListRepository(transactions);

    var originName = "C666654362";

    long startTime = System.nanoTime();
    repository.findByOrigName(originName)
            .ifPresentOrElse(IO::println, () -> IO.println("Transação não encontrada: " + originName));

    long endTime = System.nanoTime();
    IO.println("Tempo de processamento para List(ms): " + (endTime - startTime) / 1_000_000.0);

    repository = new TransactionUtils(transactions);
    var originNameMap = "C12345";

    long startTimeMap = System.nanoTime();
    repository.findByOrigName(originName)
            .ifPresentOrElse(IO::println, () -> IO.println("Transação não encontrada: " + originNameMap));

    long endTimeMap = System.nanoTime();
    IO.println("Tempo de processamento para Map(ms): " + (endTimeMap - startTimeMap) / 1_000_000.0);



}