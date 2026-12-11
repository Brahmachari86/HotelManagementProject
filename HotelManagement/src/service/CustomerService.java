package service;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import model.Customer;
import validation.ConsoleInput;
import validation.InputValidator;

public class CustomerService {

    private List<Customer> customers = new ArrayList<>();

    private Scanner sc;

    public CustomerService(Scanner sc) {
        this.sc = sc;
    }

    public void registerCustomer() {

        try {
           // System.out.print("Enter Customer ID: ");
           //  int id = Integer.parseInt(sc.nextLine());
            int id = ConsoleInput.readPositiveInt(sc, "Enter Customer ID: ");

            if (customers.stream().anyMatch(c -> c.getCustomerId() == id)) {
                System.out.println("Customer ID already exists!");
                return;
            }

            String name = getValidName();
            String phone = getValidPhone();
            String email = getValidEmail();
            int age = getValidAge();

            Customer customer = new Customer(
                id, name, phone, email, age
            );

            customers.add(customer);

            System.out.println("Customer registered successfully!");

        } catch (NumberFormatException e) {
            System.out.println("Invalid Customer ID! Enter a number.");
        }
    }

    public void viewCustomers() {

        if (customers.isEmpty()) {
            System.out.println("No customers registered yet!");
            return;
        }

        for (Customer customer : customers) {
            System.out.println(customer);
        }
    }
     
    public Customer findCustomer(int customerId) {
        for (Customer customer : customers) {
            if (customer.getCustomerId() == customerId) {
                return customer;
            }
        }
        return null;
    }
    private String getValidName() {

        while (true) {
            System.out.print("Enter Customer Name: ");
            String name = sc.nextLine().trim();

            if (InputValidator.validateName(name)) {
                return name;
            }

            System.out.println("Invalid name! Try again.");
        }
    }
    private String getValidPhone() {

        while (true) {

            System.out.print("Enter Phone Number: ");
            String phone = sc.nextLine().trim();

            // Step 1: Validate phone format
            if (!InputValidator.validatePhone(phone)) {

                System.out.println("Invalid phone number! Enter a valid 10-digit number.");
                continue;
            }

            // Step 2: Check duplicate phone number
            boolean exists = false;

            for (Customer customer : customers) {

                if (customer.getPhoneNumber().equals(phone)) {
                    exists = true;
                    break;
                }
            }

            // Step 3: Reject duplicate number
            if (exists) {

                System.out.println("This phone number is already registered!");
                continue;
            }

            return phone;
        }
    }
    private int getValidAge() {

        while (true) {
            try {
                System.out.print("Enter Age: ");
                int age = Integer.parseInt(sc.nextLine());

                if (InputValidator.validateAge(age)) {
                    return age;
                }

                System.out.println("Age must be between 18 and 100.");

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid numeric age.");
            }
        }
    }
    private String getValidEmail() {

        while (true) {
            System.out.print("Enter Email: ");
            String email = sc.nextLine().trim();

            if (InputValidator.validateEmail(email)) {
                return email;
            }

            System.out.println("Invalid email! Try again.");
        }
    }
    
}