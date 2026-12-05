package payment;

import exception.PaymentFailedException;
import order.Order;

public interface PaymentMethod {
    String getName();

    void pay(Order order) throws PaymentFailedException;
}
