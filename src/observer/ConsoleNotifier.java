package observer;

import order.Order;
import order.OrderStatus;

public class ConsoleNotifier implements OrderObserver {

    @Override
    public void update(Order order, OrderStatus status) {
        System.out.println("[Console] " + getMessage(status));
    }

    private String getMessage(OrderStatus status) {
        switch (status) {
            case NEW:
                return "Your order was created.";
            case PAID:
                return "Thank you! Your payment was received.";
            case BAKING:
                return "Your baklava is baking now.";
            case READY:
                return "Your baklava is ready.";
            case DELIVERED:
                return "Your order was delivered. Enjoy your baklava!";
            default:
                return "Your order status changed.";
        }
    }
}
