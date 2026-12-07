package observer;

import order.Order;
import order.OrderStatus;

public class SmsNotifier implements OrderObserver {

    private String phone;

    public SmsNotifier(String phone) {
        setPhone(phone);
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        if (phone == null || phone.trim().length() == 0) {
            throw new IllegalArgumentException("Please enter a phone number.");
        }
        this.phone = phone.trim();
    }

    @Override
    public void update(Order order, OrderStatus status) {
        System.out.println("[SMS to " + phone + "] " + getText(status));
    }

    private String getText(OrderStatus status) {
        switch (status) {
            case NEW:
                return "We have created your order.";
            case PAID:
                return "We received your payment. Thank you!";
            case BAKING:
                return "We are baking your baklava.";
            case READY:
                return "Your baklava is ready.";
            case DELIVERED:
                return "Your order was delivered. Enjoy!";
            default:
                return "Your order status changed.";
        }
    }
}
