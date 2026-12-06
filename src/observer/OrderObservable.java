package observer;

import order.OrderStatus;

public interface OrderObservable {

    void addObserver(OrderObserver observer);

    void removeObserver(OrderObserver observer);

    void notifyObservers(OrderStatus status);
}
