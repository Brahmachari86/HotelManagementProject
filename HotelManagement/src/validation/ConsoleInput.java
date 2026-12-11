package validation;



import java.util.Scanner;
import java.math.BigDecimal;

public class ConsoleInput {

    // Read integer with retry
    public static Integer readInt(Scanner sc, String message) {

        while (true) {

            try {
                System.out.print(message);
                return Integer.parseInt(sc.nextLine().trim());

            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a number.");
            }
        }
    }

    // Read positive integer
    public static int readPositiveInt(Scanner sc, String message) {

        while (true) {

            int value = readInt(sc, message);

            if (value > 0) {
                return value;
            }

            System.out.println("Value must be greater than zero!");
        }
    }

    // Read non-empty text
    public static String readText(Scanner sc, String message) {

        while (true) {

            System.out.print(message);
            String value = sc.nextLine().trim();

            if (!value.isEmpty()) {
                return value;
            }

            System.out.println("Input cannot be empty!");
        }
    }

    // Read BigDecimal amount
    public static BigDecimal readAmount(Scanner sc, String message) {

        while (true) {

            try {
                System.out.print(message);
                BigDecimal amount = new BigDecimal(sc.nextLine().trim());

                if (amount.compareTo(BigDecimal.ZERO) > 0
                        && amount.scale() <= 2) {
                    return amount;
                }

                System.out.println(
                    "Amount must be positive and have at most 2 decimal places."
                );

            } catch (NumberFormatException e) {
                System.out.println("Enter a valid amount!");
            }
        }
    }

    // Read Y/N confirmation
    public static boolean readConfirmation(Scanner sc, String message) {

        while (true) {

            System.out.print(message);
            String choice = sc.nextLine().trim();

            if (choice.equalsIgnoreCase("Y")) {
                return true;
            }

            if (choice.equalsIgnoreCase("N")) {
                return false;
            }

            System.out.println("Please enter Y or N.");
        }
    }
}