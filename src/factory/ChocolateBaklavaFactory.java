package factory;

import product.BaseBaklava;
import product.ChocolateBaklava;

public class ChocolateBaklavaFactory extends BaklavaFactory {
    @Override
    public BaseBaklava createBaklava() {
        return new ChocolateBaklava();
    }
}
