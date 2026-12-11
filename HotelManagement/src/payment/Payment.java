package payment;

import java.math.BigDecimal;

public interface Payment {

    void makePayment(BigDecimal amount);
}