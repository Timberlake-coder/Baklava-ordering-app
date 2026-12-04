package decorator;

import product.Baklava;

public class RoseWater extends ToppingDecorator {

    private static final double PRICE = 5000;

    public RoseWater(Baklava wrapped) {
        super(wrapped);
    }

    @Override
    public String getDescription() {
        return wrapped.getDescription() + " + Rose Water";
    }

    @Override
    public double getPrice() {
        return wrapped.getPrice() + PRICE;
    }
}