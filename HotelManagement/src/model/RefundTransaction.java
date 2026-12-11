package model;



import java.math.BigDecimal;
import java.time.LocalDateTime;

public class RefundTransaction {

    private int refundId;
    private int bookingId;
    private BigDecimal refundAmount;
    private String refundMethod;
    private LocalDateTime refundDate;

    public RefundTransaction(int refundId, int bookingId,
            BigDecimal refundAmount, String refundMethod) {

        this.refundId = refundId;
        this.bookingId = bookingId;
        this.refundAmount = refundAmount;
        this.refundMethod = refundMethod;
        this.refundDate = LocalDateTime.now();
    }

    public int getRefundId() {
        return refundId;
    }

    public int getBookingId() {
        return bookingId;
    }

    public BigDecimal getRefundAmount() {
        return refundAmount;
    }

    @Override
    public String toString() {
        return "Refund ID: " + refundId +
                "\nBooking ID: " + bookingId +
                "\nRefund Amount: ₹" + refundAmount +
                "\nRefund Method: " + refundMethod +
                "\nRefund Date: " + refundDate;
    }
}