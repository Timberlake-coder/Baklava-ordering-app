package command;

import decorator.ToppingRules;
import decorator.ToppingType;
import exception.InvalidChoiceException;
import product.Baklava;
import product.CustomBaklava;

public class AddToppingCommand implements Command {

    private CustomBaklava baklava;
    private ToppingType topping;
    private Baklava previous;

    public AddToppingCommand(CustomBaklava baklava, ToppingType topping)
            throws InvalidChoiceException {
        if (baklava == null || topping == null) {
            throw new IllegalArgumentException("Baklava and topping cannot be empty.");
        }
        if (topping == ToppingType.GOLD_LEAF) {
            ToppingRules.checkGoldLeaf(baklava.getBase());
        }
        this.baklava = baklava;
        this.topping = topping;
    }

    @Override
    public void execute() {
        previous = baklava.getDecorated();
        baklava.setDecorated(topping.wrap(previous));
        System.out.println(topping.getName() + " was added.");
    }

    @Override
    public void undo() {
        baklava.setDecorated(previous);
        System.out.println(topping.getName() + " was removed.");
    }
}
