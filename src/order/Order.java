package order;

public class Order {
    private final String id;

    public Order() {
        this.id = OrderNumberGenerator.getInstance().nextOrderId();
    }

    public String getId() {
        return id;
    }
}
