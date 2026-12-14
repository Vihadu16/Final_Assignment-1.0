import java.util.Locale;
import java.util.Scanner;

public class InputHelper {

    private static final double MAX_AMOUNT = 1_000_000;

    private final Scanner scanner = new Scanner(System.in);

    /**
     * Reads a non-empty line of text.
     */
    public String readString(String prompt) {
        while (true) {

            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            if (!line.isEmpty()) {
                return line;
            }
            System.out.println("Input cannot be empty. Please try again.");
        }
    }

    /**
     * Reads a whole number within [min, max]
     */
    public int readInt(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                int value = Integer.parseInt(line);
                if (value >= min && value <= max) {
                    return value;
                }
                System.out.printf("Please enter a number between %d and %d.%n", min, max);
            } catch (NumberFormatException e) {
                System.out.println("That is not a valid whole number.");
            }
        }
    }

    /**
     * Reads an amount grater than 0 and up to LKR 1,000,000.
     */
    public double readAmount(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                double value = Double.parseDouble(scanner.nextLine().trim());
                if (value > 0 && value <= MAX_AMOUNT) {
                    return value;
                }
                System.out.println("Enter an ammount above 0 and up to 1,000,000.");
            } catch (NumberFormatException e) {
                System.out.println("That is not a valid amount.");
            }
        }
    }

    public boolean readYesNo(String prompt) {
        while (true) {
            String answer = readString(prompt + "(y/n):").toLowerCase();
            if (answer.equals("y")) return true;
            if (answer.equals("n")) return false;
            System.out.println("Please type y or n.");
        }
    }

    /**
     * Reads   non-empty text of at most maxLength characters.
     */
    public String readString(String prompt, int maxLength) {
        while (true) {
            String value = readString(prompt);
            if (value.length() <= maxLength) {
                return value;
            }
            System.out.printf("Maximum %d charcters allowed.%n", maxLength);
        }
    }

    public String readPassword(String prompt) {
        java.io.Console console = System.console();
        if (console == null) {
            return readString(prompt);
        }
        while (true) {
            char[] chars = console.readPassword(prompt);
            if (chars != null && chars.length > 0) {
                String password = new String(chars);
                java.util.Arrays.fill(chars, ' ');
                return password;
            }
            System.out.println("Input Cannot be empty. Please try agian.");
        }
    }
}