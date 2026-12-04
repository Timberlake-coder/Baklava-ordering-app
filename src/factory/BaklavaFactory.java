package factory;

import product.Baklava;

public interface BaklavaFactory {
    Baklava create(String type);
}
