package factory;

import product.BaseBaklava;
import product.PistachioBaklava;

public class PistachioBaklavaFactory extends BaklavaFactory {
    @Override
    public BaseBaklava createBaklava() {
        return new PistachioBaklava();
    }
}
