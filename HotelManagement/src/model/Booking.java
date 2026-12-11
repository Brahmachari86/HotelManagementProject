package model;

import java.math.BigDecimal;

import service.RefundService;

public class Booking {

    private int bookingId;
    private Customer customer;
    private Room room;
    private int numberOfDays;

    private BigDecimal refundedAmount = BigDecimal.ZERO;
    private BigDecimal totalAmount;
    private BigDecimal paidAmount = BigDecimal.ZERO;

    private String bookingStatus;
   

    public Booking(int bookingId, Customer customer,
                   Room room, int numberOfDays) {

        this.bookingId = bookingId;
        this.customer = customer;
        this.room = room;
        this.numberOfDays = numberOfDays;

        this.totalAmount = BigDecimal.valueOf(room.getPricePerDay())
                .multiply(BigDecimal.valueOf(numberOfDays));

        this.bookingStatus = "CONFIRMED";
    }

    public int getBookingId() {
        return bookingId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Room getRoom() {
        return room;
    }

    public int getNumberOfDays() {
        return numberOfDays;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public BigDecimal getPaidAmount() {
        return paidAmount;
    }

    public BigDecimal getBalance() {
        return totalAmount.subtract(paidAmount);
    }

    public String getBookingStatus() {
        return bookingStatus;
    }

    public boolean isConfirmed() {
        return bookingStatus.equals("CONFIRMED");
    }

    public void addPayment(BigDecimal amount) {
        paidAmount = paidAmount.add(amount);
    }

    public void cancelBooking() {
        if (isConfirmed()) {
            bookingStatus = "CANCELLED";
        }
    }

    //@Override
   
    public String toString() {

        return "Booking ID: " + bookingId +
                "\nCustomer: " + customer.getCustomerName() +
                "\nRoom Number: " + room.getRoomNumber() +
                "\nRoom Type: " + room.getRoomType() +
                "\nNumber of Days: " + numberOfDays +
                "\nTotal Amount: ₹" + totalAmount +
                "\nPaid Amount: ₹" + paidAmount +
                "\nRemaining Balance: ₹" + getBalance() +
                "\nBooking Status: " + bookingStatus +
                "\nPayment Status: " + getPaymentStatus()+
                "\nRefunded Amount: ₹" + refundedAmount +
                "\nRefund Status: " + getRefundStatus();
                
    }
    public String getPaymentStatus() {

        if (paidAmount.compareTo(BigDecimal.ZERO) == 0) {
            return "UNPAID";
        }

        if (paidAmount.compareTo(totalAmount) == 0) {
            return "PAID";
        }

        return "PARTIALLY_PAID";
    }
    public BigDecimal getRefundedAmount() {
        return refundedAmount;
    }

    public void addRefund(BigDecimal amount) {
        refundedAmount = refundedAmount.add(amount);
    }

    public String getRefundStatus() {

        if (refundedAmount.compareTo(BigDecimal.ZERO) == 0) {
            return "NOT_REFUNDED";
        }

        if (refundedAmount.compareTo(paidAmount) == 0) {
            return "FULLY_REFUNDED";
        }

        return "PARTIALLY_REFUNDED";
    }
    
}