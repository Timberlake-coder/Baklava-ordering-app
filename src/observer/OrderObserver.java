package observer;

import order.Order;
import order.OrderStatus;

public interface OrderObserver {
    void update(Order order, OrderStatus status);
}
