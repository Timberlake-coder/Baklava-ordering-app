package decorator;

import product.Baklava;

public class GoldLeaf extends ToppingDecorator {

    private static final double PRICE = 25000;

    public GoldLeaf(Baklava wrapped) {
        super(wrapped);
    }

    @Override
    public String getDescription() {
        return wrapped.getDescription() + " + Gold Leaf";
    }

    @Override
    public double getPrice() {
        return wrapped.getPrice() + PRICE; //for gold
    }
}
