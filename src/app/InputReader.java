package app;

import java.util.Scanner;

public class InputReader {

    private Scanner scanner;

    public InputReader() {
        this.scanner = new Scanner(System.in);
    }

    public int readChoice(String prompt, int min, int max) {
        if (min > max) {
            throw new IllegalArgumentException("Minimum cannot be bigger than maximum.");
        }
        while (true) {
            System.out.println(prompt);
            String line = scanner.nextLine().trim();
            try {
                int number = Integer.parseInt(line);
                if (number >= min && number <= max) {
                    return number;
                }
                System.out.println("Please enter a number from " + min + " to " + max + ".");
            } catch (NumberFormatException e) {
                System.out.println("Sorry, this is not a number. Please try again.");
            }
        }
    }

    public String readText(String prompt) {
        while (true) {
            System.out.println(prompt);
            String line = scanner.nextLine().trim();
            if (!line.isEmpty()) {
                return line;
            }
            System.out.println("This field cannot be empty. Please try again.");
        }
    }

    public boolean readYesNo(String prompt) {
        while (true) {
            System.out.println(prompt + " (y/n)");
            String line = scanner.nextLine().trim();
            if (line.equalsIgnoreCase("y")) {
                return true;
            }
            if (line.equalsIgnoreCase("n")) {
                return false;
            }
            System.out.println("Please type y for yes or n for no.");
        }
    }

    public String readPhone(String prompt) {
        while (true) {
            System.out.println(prompt);
            String line = scanner.nextLine().trim().replace(" ", "");
            if (isValidPhone(line)) {
                return line;
            }
            System.out.println("Please enter a phone number like +998901234567.");
        }
    }

    private boolean isValidPhone(String phone) {
        if (!phone.startsWith("+998") || phone.length() != 13) {
            return false;
        }
        for (int i = 4; i < phone.length(); i++) {
            if (!Character.isDigit(phone.charAt(i))) {
                return false;
            }
        }
        return true;
    }
}