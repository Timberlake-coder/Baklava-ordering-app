package decorator;

import product.Baklava;

public class IceCreamScoop extends ToppingDecorator {

    private static final double PRICE = 8000;

    public IceCreamScoop(Baklava wrapped) {
        super(wrapped);
    }

    @Override
    public String getDescription() {
        return wrapped.getDescription() + " + Ice Cream Scoop";
    }

    @Override
    public double getPrice() {
        return wrapped.getPrice() + PRICE;
    }
}