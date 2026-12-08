package factory;

import product.BaseBaklava;

public abstract class BaklavaFactory {
    public abstract BaseBaklava createBaklava();

    public BaseBaklava orderBaklava() {
        BaseBaklava baklava = createBaklava();
        System.out.println("You chose " + baklava.getName() + ". Let us customise it.");
        return baklava;
    }
}
