package decorator;

import product.Baklava;

public class ClottedCream extends ToppingDecorator {

    private static final double PRICE = 10000;

    public ClottedCream(Baklava wrapped) {
        super(wrapped);
    }

    @Override
    public String getDescription() {
        return wrapped.getDescription() + " + Clotted Cream";
    }

    @Override
    public double getPrice() {
        return wrapped.getPrice() + PRICE;
    }
}