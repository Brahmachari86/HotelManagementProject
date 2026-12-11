package service;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

import model.Customer;
import model.Room;
import model.Booking;

import exception.BookingNotFoundException;

import validation.ConsoleInput;

public class BookingService {

    private Map<Integer, Booking> bookings = new HashMap<>();

    private Scanner sc;
    private CustomerService customerService;
    private RoomService roomService;
    private RefundService refundService;

    private int bookingCounter = 1001;

    public BookingService(Scanner sc,
            CustomerService customerService,
            RoomService roomService,
            RefundService refundService) {

        this.sc = sc;
        this.customerService = customerService;
        this.roomService = roomService;
        this.refundService = refundService;
    }

    // Book Room
    public void bookRoom() {

        try {

            // Customer ID validation
            Customer customer = null;

            while (customer == null) {

                int customerId = ConsoleInput.readPositiveInt(
                        sc, "Enter Customer ID: "
                );

                customer = customerService.findCustomer(customerId);

                if (customer == null) {
                    System.out.println("Customer not found! Try again.");
                }
            }

            // Room ID validation
            Room room = null;

            while (room == null) {

                int roomId = ConsoleInput.readPositiveInt(
                        sc, "Enter Room ID: "
                );

                room = roomService.findRoom(roomId);

                if (room == null) {
                    System.out.println("Room not found! Try again.");
                    continue;
                }

                if (!room.isAvailable()) {
                    System.out.println(
                            "Room is not available! Choose another room."
                    );
                    room = null;
                }
            }

            // Number of days validation
            int days = 0;

            while (days == 0) {

                days = ConsoleInput.readPositiveInt(
                        sc, "Enter Number of Days: "
                );

                if (days > 365) {
                    System.out.println(
                            "Days must be between 1 and 365!"
                    );
                    days = 0;
                }
            }

            // Create booking
            Booking booking = new Booking(
                    bookingCounter, customer, room, days
            );

            bookings.put(bookingCounter, booking);

            room.setAvailable(false);

            System.out.println("\nBooking Successful!");
            System.out.println(booking);

            bookingCounter++;

        } catch (Exception e) {

            System.out.println("Booking failed: " + e.getMessage());
        }
    }

    // View All Bookings
    public void viewBookings() {

        if (bookings.isEmpty()) {
            System.out.println("No bookings found!");
            return;
        }

        for (Booking booking : bookings.values()) {
            System.out.println("\n" + booking);
            System.out.println("--------------------------");
        }
    }

    // Find Booking By ID
    public Booking findBooking(int bookingId) {
        return bookings.get(bookingId);
    }

    // Cancel Booking
    public void cancelBooking() {

        try {

            int bookingId = ConsoleInput.readPositiveInt(
                    sc, "Enter Booking ID: "
            );

            Booking booking = findBooking(bookingId);

            if (booking == null) {
                throw new BookingNotFoundException(
                        "Booking not found!"
                );
            }

            if (!booking.isConfirmed()) {
                System.out.println("Booking is already cancelled!");
                return;
            }

            System.out.println("\n===== BOOKING DETAILS =====");
            System.out.println(booking);

            // Confirmation using ConsoleInput
            boolean confirm = ConsoleInput.readConfirmation(
                    sc, "Are you sure you want to cancel? (Y/N): "
            );

            if (!confirm) {
                System.out.println("Cancellation stopped.");
                return;
            }

            // Process refund before completing cancellation
            refundService.processRefund(booking);

            // Update booking status
            booking.cancelBooking();

            // Release room
            booking.getRoom().setAvailable(true);

            System.out.println("\nBooking cancelled successfully!");
            System.out.println("Room is now available.");

        } catch (BookingNotFoundException e) {

            System.out.println(e.getMessage());
        }
    }

    // View Booking Details
    public void viewBookingDetails() {

        try {

            int bookingId = ConsoleInput.readPositiveInt(
                    sc, "Enter Booking ID: "
            );

            Booking booking = findBooking(bookingId);

            if (booking == null) {
                throw new BookingNotFoundException(
                        "Booking ID not found!"
                );
            }

            System.out.println("\n===== BOOKING DETAILS =====");
            System.out.println(booking);

        } catch (BookingNotFoundException e) {

            System.out.println(e.getMessage());
        }
    }

    // View Payment Status
    public void viewPaymentStatus() {

        try {

            int bookingId = ConsoleInput.readPositiveInt(
                    sc, "Enter Booking ID: "
            );

            Booking booking = findBooking(bookingId);

            if (booking == null) {
                throw new BookingNotFoundException(
                        "Booking not found!"
                );
            }

            System.out.println("\n===== PAYMENT STATUS =====");

            System.out.println("Booking ID: " +
                    booking.getBookingId());

            System.out.println("Customer: " +
                    booking.getCustomer().getCustomerName());

            System.out.println("Total Amount: ₹" +
                    booking.getTotalAmount());

            System.out.println("Paid Amount: ₹" +
                    booking.getPaidAmount());

            System.out.println("Remaining Balance: ₹" +
                    booking.getBalance());

            System.out.println("Payment Status: " +
                    booking.getPaymentStatus());

            System.out.println("Booking Status: " +
                    booking.getBookingStatus());

        } catch (BookingNotFoundException e) {

            System.out.println(e.getMessage());
        }
    }
}