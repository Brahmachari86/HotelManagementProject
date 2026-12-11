package payment;

import java.math.BigDecimal;

public class CardPayment implements Payment {

    @Override
    public void makePayment(BigDecimal amount) {

        System.out.println("Card payment successful!");
        System.out.println("Amount: ₹" + amount);
    }
}