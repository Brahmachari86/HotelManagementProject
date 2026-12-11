# 🏨 Hotel Management System – Core Java

## 📌 Project Overview

The Hotel Management System is a console-based Java application developed using Core Java and Object-Oriented Programming concepts. It helps manage hotel operations such as customer registration, room management, room bookings, cancellations, payments, and refunds.

The application uses Java Collections to store and manage data during runtime, with separate model, service, validation, payment, and exception packages for better code organization.

## 🚀 Features

1. **Register Customer** – Register customers with personal details and input validation.
2. **Add Room** – Add rooms with unique room IDs, room numbers, and room types.
3. **View Customers** – Display all registered customers.
4. **View Rooms** – Display room details and availability.
5. **Book Room** – Book available rooms for registered customers.
6. **Cancel Booking** – Cancel bookings and process simulated refunds when applicable.
7. **Make Payment** – Make full or partial payments using Cash, UPI, or Card.
8. **View Booking Details** – View individual booking information.
9. **View Payment History** – Display payment transaction records.
10. **View Booking Payment Status** – Check paid, unpaid, and partially paid booking status.
11. **View Refund History** – Display refund transaction records.
12. **Exit** – Exit the application.

## 🛠️ Technologies Used

- Java
- Object-Oriented Programming (OOP)
- Java Collections Framework
  - ArrayList
  - HashMap
- Exception Handling
- Interfaces
- BigDecimal for financial calculations
- Java Scanner for console input
- LocalDateTime for transaction dates

## 🏗️ Project Architecture

The application follows a layered package structure to separate data models, business logic, payment processing, validation, and exception handling.

```text
HotelManagementSystem/
│
├── src/
│   │
│   ├── model/
│   │   ├── Customer.java
│   │   ├── Room.java
│   │   ├── Booking.java
│   │   ├── PaymentTransaction.java
│   │   └── RefundTransaction.java
│   │
│   ├── service/
│   │   ├── CustomerService.java
│   │   ├── RoomService.java
│   │   ├── BookingService.java
│   │   ├── PaymentService.java
│   │   └── RefundService.java
│   │
│   ├── payment/
│   │   ├── Payment.java
│   │   ├── CashPayment.java
│   │   ├── UpiPayment.java
│   │   └── CardPayment.java
│   │
│   ├── validation/
│   │   ├── InputValidator.java
│   │   └── ConsoleInput.java
│   │
│   ├── exception/
│   │   ├── RoomNotAvailableException.java
│   │   ├── BookingNotFoundException.java
│   │   └── PaymentException.java
│   │
│   └── main/
│       └── HotelManagementApp.java
│
└── README.md
```

## 🧩 Architecture Explanation

| Package | Responsibility |
|---|---|
| `model` | Contains Customer, Room, Booking, PaymentTransaction, and RefundTransaction classes. |
| `service` | Handles customer, room, booking, payment, and refund business logic. |
| `payment` | Implements different payment methods using the Payment interface. |
| `validation` | Handles input validation and reusable console input operations. |
| `exception` | Contains custom exceptions for booking, room availability, and payment errors. |
| `main` | Contains the main application entry point and menu-driven operations. |

## 💡 OOP Concepts Implemented

- **Encapsulation:** Uses private fields and public getters/setters in model classes.
- **Abstraction:** Uses the Payment interface to define a common payment operation.
- **Polymorphism:** Supports Cash, UPI, and Card payment implementations through the Payment interface.
- **Exception Handling:** Uses custom exceptions and input validation to handle invalid operations.

## 💰 Room Pricing

The application uses fixed room prices based on room type.

| Room Type | Price Per Day |
|---|---:|
| NON-AC | ₹1,000 |
| AC | ₹1,500 |
| DELUXE | ₹2,500 |

The total booking amount is calculated based on the room price and number of days.

## ▶️ How to Run the Project

### Prerequisites

- Java JDK 8 or above
- Eclipse / IntelliJ IDEA / VS Code
- Basic knowledge of running Java applications

### Steps

1. Clone the repository:

```bash
git clone https://github.com/YOUR_USERNAME/HotelManagementSystem.git
```

2. Open the project in your preferred Java IDE.

3. Locate the main class:

```text
src/main/HotelManagementApp.java
```

4. Run `HotelManagementApp.java`.

5. Use the console menu to access the available operations.

## 📋 Sample Console Menu

```text
========== HOTEL MANAGEMENT SYSTEM ==========

1. Register Customer
2. Add Room
3. View Customers
4. View Rooms
5. Book Room
6. Cancel Booking
7. Make Payment
8. View Booking Details
9. View Payment History
10. View Booking Payment Status
11. View Refund History
12. Exit

Enter your choice:
```

## 🔄 Application Workflow

1. Register a customer.
2. Add rooms with the required room type.
3. View available rooms.
4. Book a room for a registered customer.
5. Make full or partial payments.
6. View booking details and payment status.
7. Cancel a booking when required.
8. View payment and refund histories.

## ⚠️ Important Notes

- This is a console-based application.
- Data is stored in Java Collections (`ArrayList` and `HashMap`) during runtime.
- No database is connected.
- Application data is lost when the program terminates.
- Payment and refund operations are simulated; no real financial transactions are performed.



**Naveen Chakravarthi**

