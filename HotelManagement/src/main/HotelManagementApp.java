package main;

import java.util.Scanner;

import service.CustomerService;
import service.PaymentService;
import service.RefundService;
import service.RoomService;
import validation.ConsoleInput;
import service.BookingService;

public class HotelManagementApp {

    public static void main(String[] args)  {
       
    	Scanner sc = new Scanner(System.in);

    	CustomerService customerService =
    	        new CustomerService(sc);

    	RoomService roomService =
    	        new RoomService(sc);

    	RefundService refundService =
    	        new RefundService();

    	BookingService bookingService =
    	        new BookingService(
    	                sc,
    	                customerService,
    	                roomService,
    	                refundService
    	        );

    	PaymentService paymentService =
    	        new PaymentService(sc, bookingService);
        while (true) {

        	System.out.println("\n===== HOTEL MANAGEMENT SYSTEM =====");
        	System.out.println("1. Register Customer");
        	System.out.println("2. Add Room");
        	System.out.println("3. View Customers");
        	System.out.println("4. View Rooms");
        	System.out.println("5. Book Room");
        	System.out.println("6. Cancel Booking");
        	System.out.println("7. Make Payment");
        	System.out.println("8. View Booking Details");
        	System.out.println("9. View Payment History");
        	System.out.println("10. View Booking Payment Status");
        	System.out.println("11. View Refund History");
        	System.out.println("12. Exit");
        

        	

           // String choice = sc.nextLine();
   
        	int choice = ConsoleInput.readInt(sc, "Enter your choice: ");

        	switch (choice) {

            case 1:
                customerService.registerCustomer();
                break;

            case 2:
                roomService.addRoom();
                break;

            case 3:
                customerService.viewCustomers();
                break;

            case 4:
                roomService.viewRooms();
                break;

            case 5:
                bookingService.bookRoom();
                break;

            case 6:
                bookingService.cancelBooking();
                break;

            case 7:
                paymentService.makePayment();
                break;

            case 8:
                bookingService.viewBookingDetails();
                break;

            case 9:
                paymentService.viewTransactions();
                break;

            case 10:
                bookingService.viewPaymentStatus();
                break;

            case 11:
                refundService.viewRefundHistory();
                break;
 
            case 12:
                System.out.println("Thank you for using Hotel Management System!");
                sc.close();
                return;

            default:
                System.out.println("Invalid menu choice! Choose between 1 and 12.");
        }
        }
    }
}