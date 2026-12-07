package payment;

import exception.PaymentFailedException;
import order.Order;

import java.util.Locale;

public class CashPayment implements PaymentMethod {
    private double cashGiven;

    public CashPayment(double cashGiven) {
        setCashGiven(cashGiven);
    }

    public double getCashGiven() {
        return cashGiven;
    }

    public void setCashGiven(double cashGiven) {
        if (cashGiven < 0) {
            throw new IllegalArgumentException("Cash amount cannot be negative.");
        }
        this.cashGiven = cashGiven;
    }

    @Override
    public String getName() {
        return "Cash payment";
    }

    @Override
    public void pay(Order order) throws PaymentFailedException {
        double total = order.getTotal();

        if (cashGiven < total) {
            double missing = total - cashGiven;
            throw new PaymentFailedException(
                    "Not enough cash. Please add " + formatUzs(missing) + ".");
        }

        double change = cashGiven - total;
        System.out.println("Payment successful. Paid " + formatUzs(total)
                + " in cash. Your change is " + formatUzs(change) + ".");
    }

    private String formatUzs(double amount) {
        return String.format(Locale.US, "%,.0f", amount).replace(',', ' ') + " UZS";
    }
}
