package model;

public class Customer {

    private int customerId;
    private String customerName;
    private String phoneNumber;
    private String email;
    private int age;

    // Parameterized constructor
    public Customer(int customerId, String customerName,
                    String phoneNumber, String email, int age) {

        this.customerId = customerId;
        this.customerName = customerName;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.age = age;
    }

    // Getters and Setters
    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    // Display customer details
    public void displayCustomerDetails() {
        System.out.println("Customer ID: " + customerId);
        System.out.println("Customer Name: " + customerName);
        System.out.println("Phone Number: " + phoneNumber);
        System.out.println("Email: " + email);
        System.out.println("Age: " + age);
    }

    // toString()
    @Override
    public String toString() {
        return "Customer ID: " + customerId +
                ", Name: " + customerName +
                ", Phone: " + phoneNumber +
                ", Email: " + email +
                ", Age: " + age;
    }
}