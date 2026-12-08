package payment;

import exception.PaymentFailedException;
import order.Order;

import java.util.Locale;

public class CardPayment implements PaymentMethod {
    private String cardNumber;
    private double balance;

    public CardPayment(String cardNumber) {
        setCardNumber(cardNumber);
        this.balance = 500000;
    }

    public void setCardNumber(String cardNumber) {
        if (cardNumber == null) {
            throw new IllegalArgumentException("The card number must have exactly 16 digits. Please try again.");
        }
        String trimmed = cardNumber.trim();
        if (trimmed.length() != 16) {
            throw new IllegalArgumentException("The card number must have exactly 16 digits. Please try again.");
        }
        for (int i = 0; i < trimmed.length(); i++) {
            char c = trimmed.charAt(i);
            if (c < '0' || c > '9') {
                throw new IllegalArgumentException("The card number must contain only digits. Please try again.");
            }
        }
        this.cardNumber = trimmed;
    }

    public double getBalance() {
        return balance;
    }

    @Override
    public String getName() {
        return "Card payment";
    }

    @Override
    public void pay(Order order) throws PaymentFailedException {
        double total = order.getTotal();

        if (total > balance) {
            throw new PaymentFailedException(
                    "Not enough money on the card. Please choose another payment method.");
        }

        balance = balance - total;
        System.out.println("Payment successful. Paid " + formatUzs(total)
                + " by card **** **** **** " + getLastFourDigits() + ".");
    }

    private String getLastFourDigits() {
        return cardNumber.substring(12);
    }

    private String formatUzs(double amount) {
        return String.format(Locale.US, "%,.0f", amount).replace(',', ' ') + " UZS";
    }
}