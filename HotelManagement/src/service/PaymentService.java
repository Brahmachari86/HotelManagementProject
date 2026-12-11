package service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import model.Booking;
import model.PaymentTransaction;

import payment.Payment;
import payment.CashPayment;
import payment.UpiPayment;
import validation.ConsoleInput;
import payment.CardPayment;

import exception.PaymentException;

public class PaymentService {

    private Scanner sc;
    private BookingService bookingService;

    private List<PaymentTransaction> transactions =
            new ArrayList<>();

    private int transactionCounter = 5001;

    public PaymentService(Scanner sc,
                          BookingService bookingService) {

        this.sc = sc;
        this.bookingService = bookingService;
    }

    public void makePayment() {

        try {

            System.out.print("Enter Booking ID: ");
            int bookingId = Integer.parseInt(sc.nextLine());

            Booking booking = bookingService.findBooking(bookingId);

            if (booking == null) {
                throw new PaymentException("Booking not found!");
            }

            if (!booking.isConfirmed()) {
                throw new PaymentException(
                        "Payment is not allowed for cancelled bookings!");
            }

            if (booking.getBalance().compareTo(BigDecimal.ZERO) <= 0) {
                throw new PaymentException(
                        "This booking is already fully paid!");
            }

            System.out.println("\nTotal Amount: ₹" +
                    booking.getTotalAmount());

            System.out.println("Already Paid: ₹" +
                    booking.getPaidAmount());

            System.out.println("Remaining Balance: ₹" +
                    booking.getBalance());

            System.out.print("\nEnter Payment Amount: ₹");

//            BigDecimal amount =
//                    new BigDecimal(sc.nextLine().trim());
            BigDecimal amount = ConsoleInput.readAmount(
            	    sc, "Enter Payment Amount: "
            	);

            if (amount.compareTo(BigDecimal.ZERO) <= 0) {
                throw new PaymentException(
                        "Payment amount must be greater than zero!");
            }

            if (amount.stripTrailingZeros().scale() > 2) {
                throw new PaymentException(
                        "Payment can have a maximum of 2 decimal places!");
            }

            if (amount.compareTo(booking.getBalance()) > 0) {
                throw new PaymentException(
                        "Payment exceeds the remaining balance!");
            }

            System.out.println("\nSelect Payment Method:");
            System.out.println("1. Cash");
            System.out.println("2. UPI");
            System.out.println("3. Card");

            System.out.print("Enter choice: ");

            String choice = sc.nextLine();

            Payment payment;
            String method;

            switch (choice) {

                case "1":
                    payment = new CashPayment();
                    method = "CASH";
                    break;

                case "2":
                    payment = new UpiPayment();
                    method = "UPI";
                    break;

                case "3":
                    payment = new CardPayment();
                    method = "CARD";
                    break;

                default:
                    throw new PaymentException(
                            "Invalid payment method!");
            }

            // Process simulated payment
            payment.makePayment(amount);

            // Update booking payment details
            booking.addPayment(amount);

            // Save transaction
            PaymentTransaction transaction =
                    new PaymentTransaction(
                            transactionCounter,
                            bookingId,
                            amount,
                            method
                    );

            transactions.add(transaction);

            System.out.println("\nTransaction saved successfully!");

            System.out.println("Transaction ID: " +
                    transactionCounter);

            System.out.println("Remaining Balance: ₹" +
                    booking.getBalance());

            if (booking.getBalance().compareTo(BigDecimal.ZERO) == 0) {
                System.out.println("Booking payment completed!");
            }

            transactionCounter++;

        } catch (NumberFormatException e) {

            System.out.println(
                    "Please enter valid numeric input!");

        } catch (PaymentException e) {

            System.out.println("Payment Error: " + e.getMessage());
        }
    }

    public void viewTransactions() {

        if (transactions.isEmpty()) {
            System.out.println("No payment transactions found!");
            return;
        }

        System.out.println("\n===== PAYMENT HISTORY =====");

        for (PaymentTransaction transaction : transactions) {
            System.out.println(transaction);
            System.out.println("--------------------------");
        }
    }
}