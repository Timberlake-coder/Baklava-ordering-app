package factory;

import product.BaseBaklava;
import product.ClassicWalnutBaklava;

public class WalnutBaklavaFactory extends BaklavaFactory {
    @Override
    public BaseBaklava createBaklava() {
        return new ClassicWalnutBaklava();
    }
}
