import br.com.zenon.fraud.dto.Customer;
import br.com.zenon.fraud.dto.PaymentType;
import br.com.zenon.fraud.dto.Transaction;

import java.math.BigDecimal;

void main() {

    Customer customerOrg = new Customer("C1231006815", BigDecimal.valueOf(170136.00),
            BigDecimal.valueOf(160296.36));
    Customer customerDest = new Customer("M1979787155", BigDecimal.valueOf(00.00),
            BigDecimal.valueOf(00.00));

    Customer customerOrigTransaction2 = new Customer("C1280323807", BigDecimal.valueOf(850002.52),
            BigDecimal.valueOf(00.00));
    Customer customerDestTransaction2 = new Customer("C873221189", BigDecimal.valueOf(6510099.11),
            BigDecimal.valueOf(7360101.63));

    Transaction transaction1 = new Transaction(
            1,
            PaymentType.PAYMENT,
            BigDecimal.valueOf(9839.64),
            customerOrg,
            customerDest,
            false,
            false);

    Transaction transaction2 = new Transaction(
            743,
            PaymentType.CASH_OUT,
            BigDecimal.valueOf(850002.52),
            customerOrigTransaction2,
            customerDestTransaction2,
            true,
            false);
}
