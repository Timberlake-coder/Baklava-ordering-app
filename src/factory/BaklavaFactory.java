package factory;

import product.BaseBaklava;

public abstract class BaklavaFactory {
    public abstract BaseBaklava createBaklava();

    public BaseBaklava orderBaklava() {
        BaseBaklava baklava = createBaklava();
        System.out.println("Your " + baklava.getName() + " is ready to customise.");
        return baklava;
    }
}
