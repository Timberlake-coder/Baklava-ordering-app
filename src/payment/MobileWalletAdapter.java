package payment;

import exception.PaymentFailedException;
import order.Order;

public class MobileWalletAdapter implements PaymentMethod {

    private static final int TIYIN_IN_UZS = 100;

    private MobileWalletApi api;
    private String phone;

    public MobileWalletAdapter(MobileWalletApi api, String phone) {
        if (api == null) {
            throw new IllegalArgumentException("Mobile wallet is not connected.");
        }
        if (phone == null || phone.trim().length() == 0) {
            throw new IllegalArgumentException("Please enter a phone number.");
        }
        this.api = api;
        this.phone = phone.trim();
    }

    @Override
    public void pay(Order order) throws PaymentFailedException {
        if (order == null) {
            throw new PaymentFailedException("There is no order to pay for.");
        }

        double totalInUzs = order.getTotal();
        long amountInTiyin = Math.round(totalInUzs * TIYIN_IN_UZS);

        String result = api.sendPayment(phone, amountInTiyin);

        if (result.equals("REJECTED")) {
            throw new PaymentFailedException("Your payment of " + formatUzs(totalInUzs)
                    + " was rejected by the mobile wallet. Please check your balance.");
        }

        System.out.println("Thank you! You paid " + formatUzs(totalInUzs) + " by mobile wallet.");
    }

    @Override
    public String getName() {
        return "Mobile wallet";
    }

    private String formatUzs(double amount) {
        String text = String.format(java.util.Locale.US, "%,.0f", amount);
        return text.replace(',', ' ') + " UZS";
    }
}
