package validation;

public class InputValidator {

    // Name validation
    public static boolean validateName(String name) {
        return name.matches("[a-zA-Z ]+");
    }

    // Phone validation
    public static boolean validatePhone(String phone) {
        return phone.matches("[6-9][0-9]{9}");
    }

    // Email validation
    public static boolean validateEmail(String email) {
        return email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    }

    // Age validation
    public static boolean validateAge(int age) {
        return age >= 18 && age <= 100;
    }
    public static boolean validateRoomType(String type) {

        return type.equalsIgnoreCase("AC") ||
               type.equalsIgnoreCase("NON-AC") ||
               type.equalsIgnoreCase("DELUXE");
    }

    public static boolean validatePrice(double price) {

        return price > 0 && Double.isFinite(price);
    }
    public static boolean validatePositiveId(int id) {
        return id > 0;
    }

    public static boolean validateRoomNumber(int number) {
        return number > 0;
    }
    public static boolean validateDays(int days) {
        return days >= 1 && days <= 365;
    }
  
    
}