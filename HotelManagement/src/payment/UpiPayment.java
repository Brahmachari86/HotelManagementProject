package payment;

import java.math.BigDecimal;

public class UpiPayment implements Payment {

    @Override
    public void makePayment(BigDecimal amount) {

        System.out.println("UPI payment successful!");
        System.out.println("Amount: ₹" + amount);
    }
}