package order;

public class OrderNumberGenerator {
    private static OrderNumberGenerator instance;
    private int lastNumber = 0;

    private OrderNumberGenerator() {
    }

    public static OrderNumberGenerator getInstance() {
        if (instance == null) {
            instance = new OrderNumberGenerator();
        }
        return instance;
    }

    public String nextOrderId() {
        return String.format("BK-%03d", ++lastNumber);
    }
}
