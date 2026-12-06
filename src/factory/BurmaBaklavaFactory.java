package factory;

import product.BaseBaklava;
import product.BurmaBaklava;

public class BurmaBaklavaFactory extends BaklavaFactory {
    @Override
    public BaseBaklava createBaklava() {
        return new BurmaBaklava();
    }
}
