package decorator;

import product.Baklava;

public abstract class ToppingDecorator implements Baklava {

    protected Baklava wrapped;

    public ToppingDecorator(Baklava wrapped) {
        this.wrapped = wrapped;
    }

    @Override
    public String getDescription() {
        return wrapped.getDescription();
    }

    @Override
    public double getPrice() {
        return wrapped.getPrice();
    }
}