package payment;

import app.InputReader;
import exception.PaymentFailedException;
import order.Order;

public class Checkout {

    private InputReader inputReader;
    private MobileWalletApi walletApi;
    private String paidWith;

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

    public String getPaidWith() {
        return paidWith;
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
                paidWith = method.getName();
                return true;
            } catch (PaymentFailedException e) {
                System.out.println(e.getMessage());
                if (!inputReader.readYesNo("Would you like to try again?")) {
                    System.out.println("Checkout cancelled. Your order was not paid.");
                    return false;
                }
            }
        }
    }

    // Returns the chosen payment method, or null if the customer cancels.
    private PaymentMethod chooseMethod() {
        int choice = inputReader.readChoice("Please choose a payment method:\n"
                + "1 - Card\n2 - Cash\n3 - Mobile wallet\n0 - Cancel", 0, 3);
        switch (choice) {
            case 1:
                return createCardPayment();
            case 2:
                return createCashPayment();
            case 3:
                return createWalletPayment();
            default:
                return null;
        }
    }

    private PaymentMethod createCardPayment() {
        while (true) {
            String number = inputReader.readText("Please enter your 16-digit card number:");
            try {
                return new CardPayment(number.replace(" ", ""));
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private PaymentMethod createCashPayment() {
        int cash = inputReader.readChoice("How much cash do you give (in UZS)?", 0, 1000000000);
        return new CashPayment(cash);
    }

    private PaymentMethod createWalletPayment() {
        String phone = inputReader.readPhone("Please enter your wallet phone number (+998...):");
        return new MobileWalletAdapter(walletApi, phone);
    }
}