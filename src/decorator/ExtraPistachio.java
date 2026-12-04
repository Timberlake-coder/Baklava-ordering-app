package decorator;

import product.Baklava;

public class ExtraPistachio extends ToppingDecorator {

    private static final double PRICE = 12000;

    public ExtraPistachio(Baklava wrapped) {
        super(wrapped);
    }

    @Override
    public String getDescription() {
        return wrapped.getDescription() + " + Extra Pistachio";
    }

    @Override
    public double getPrice() {
        return wrapped.getPrice() + PRICE;
    }
}