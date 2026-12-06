package product;

public enum Syrup {
    SUGAR("Sugar syrup", 0),
    HONEY("Honey syrup", 8000),
    SUGAR_FREE("Sugar-free syrup", 5000);

    private final String label;
    private final double price;

    Syrup(String label, double price) {
        this.label = label;
        this.price = price;
    }

    public String getLabel() {
        return label;
    }

    public double getPrice() {
        return price;
    }
}