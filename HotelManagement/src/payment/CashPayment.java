
package payment;

import java.math.BigDecimal;

public class CashPayment implements Payment {

    @Override
    public void makePayment(BigDecimal amount) {

        System.out.println("Cash payment successful!");
        System.out.println("Amount: ₹" + amount);
    }
}