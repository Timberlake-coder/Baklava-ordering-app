package order;

import observer.OrderObservable;
import observer.OrderObserver;
import product.Baklava;

import java.util.ArrayList;
import java.util.List;

public class Order implements OrderObservable {

    private final String id;
    private final List<Baklava> boxes;
    private OrderStatus status;
    private List<OrderObserver> observers;

    public Order(Cart cart) {
        if (cart == null || cart.isEmpty()) {
            throw new IllegalArgumentException("Your cart is empty. Please add at least one box.");
        }
        this.id = OrderNumberGenerator.getInstance().nextOrderId();
        this.boxes = cart.getBoxes();
        this.status = OrderStatus.NEW;
        this.observers = new ArrayList<OrderObserver>();
    }

    public String getId() {
        return id;
    }

    public List<Baklava> getBoxes() {
        return new ArrayList<Baklava>(boxes);
    }

    public double getTotal() {
        double total = 0;
        for (Baklava box : boxes) {
            total += box.getPrice();
        }
        return total;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus newStatus) {
        if (newStatus == null) {
            throw new IllegalArgumentException("Please choose an order status.");
        }
        this.status = newStatus;
        notifyObservers(newStatus);
    }

    @Override
    public void addObserver(OrderObserver observer) {
        if (observer == null) {
            throw new IllegalArgumentException("Observer is missing.");
        }
        if (!observers.contains(observer)) {
            observers.add(observer);
        }
    }

    @Override
    public void removeObserver(OrderObserver observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers(OrderStatus status) {
        for (OrderObserver observer : observers) {
            observer.update(this, status);
        }
    }
}