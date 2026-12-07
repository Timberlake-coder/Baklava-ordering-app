package observer;

import order.Order;
import order.OrderStatus;

public class KitchenDisplay implements OrderObserver {

    @Override
    public void update(Order order, OrderStatus status) {
        if (status == OrderStatus.PAID) {
            System.out.println("[Kitchen] A new paid order has arrived. Please start baking.");
        }
    }
}
