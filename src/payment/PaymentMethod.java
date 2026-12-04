package payment;

import exception.PaymentFailedException;
import order.Order;

public interface PaymentMethod {
    void pay(Order order) throws PaymentFailedException;
}
