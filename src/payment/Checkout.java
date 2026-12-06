package payment;

import app.InputReader;
import exception.PaymentFailedException;
import order.Order;

public class Checkout {

    private InputReader inputReader;
    private MobileWalletApi walletApi;

    public Checkout(InputReader inputReader, MobileWalletApi walletApi) {
        if (inputReader == null) {
            throw new IllegalArgumentException("Input reader is missing.");
        }
        if (walletApi == null) {
            throw new IllegalArgumentException("Mobile wallet is not connected.");
        }
        this.inputReader = inputReader;
        this.walletApi = walletApi;
    }

    // Returns true if the order was paid, false if the customer cancelled.
    public boolean checkout(Order order) {
        while (true) {
            PaymentMethod method = chooseMethod();

            if (method == null) {
                System.out.println("Checkout cancelled. Your order was not paid.");
                return false;
            }

            try {
                method.pay(order);
                return true;
            } catch (PaymentFailedException e) {
                System.out.println(e.getMessage());
                if (!askRetry()) {
                    System.out.println("Checkout cancelled. Your order was not paid.");
                    return false;
                }
            }
        }
    }

    // Returns the chosen payment method, or null if the customer cancels.
    private PaymentMethod chooseMethod() {
        while (true) {
            System.out.println("Please choose a payment method:");
            System.out.println("1 - Card");
            System.out.println("2 - Cash");
            System.out.println("3 - Mobile wallet");
            System.out.println("0 - Cancel");

            String choice = askUser("Your choice: ");

            if (choice.equals("1")) {
                return new CardPayment();
            } else if (choice.equals("2")) {
                return new CashPayment();
            } else if (choice.equals("3")) {
                String phone = askUser("Please enter your phone number: ");
                try {
                    return new MobileWalletAdapter(walletApi, phone);
                } catch (IllegalArgumentException e) {
                    System.out.println(e.getMessage());
                }
            } else if (choice.equals("0")) {
                return null;
            } else {
                System.out.println("Sorry, this choice is not valid. Please enter 1, 2, 3 or 0.");
            }
        }
    }

    private boolean askRetry() {
        while (true) {
            String answer = askUser("Would you like to try again? (yes/no): ");

            if (answer.equalsIgnoreCase("yes")) {
                return true;
            } else if (answer.equalsIgnoreCase("no")) {
                return false;
            } else {
                System.out.println("Please answer yes or no.");
            }
        }
    }

    // The only place that uses InputReader.
    private String askUser(String message) {
        return inputReader.readLine(message).trim();
    }
}
