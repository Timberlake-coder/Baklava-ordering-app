package decorator;

import exception.InvalidChoiceException;
import product.BaseBaklava;

public class ToppingRules {

    public static void checkGoldLeaf(BaseBaklava base) throws InvalidChoiceException {
        if (!base.allowsGoldLeaf()) {
            throw new InvalidChoiceException("Sorry, Gold Leaf cannot be added to "
                    + base.getName() + ". Please choose another topping.");
        }
    }
}