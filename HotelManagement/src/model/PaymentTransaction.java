package model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class PaymentTransaction {

    private int transactionId;
    private int bookingId;
    private BigDecimal amount;
    private String paymentMethod;
    private LocalDateTime paymentDate;

    public PaymentTransaction(int transactionId,
                              int bookingId,
                              BigDecimal amount,
                              String paymentMethod) {

        this.transactionId = transactionId;
        this.bookingId = bookingId;
        this.amount = amount;
        this.paymentMethod = paymentMethod;
        this.paymentDate = LocalDateTime.now();
    }

    @Override
    public String toString() {

        return "\nTransaction ID: " + transactionId +
                "\nBooking ID: " + bookingId +
                "\nAmount: ₹" + amount +
                "\nPayment Method: " + paymentMethod +
                "\nDate: " + paymentDate;
    }
}