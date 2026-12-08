package command;

import product.CustomBaklava;
import product.Syrup;

public class ChangeSyrupCommand implements Command {

    private CustomBaklava baklava;
    private Syrup newSyrup;
    private Syrup oldSyrup;

    public ChangeSyrupCommand(CustomBaklava baklava, Syrup newSyrup) {
        if (baklava == null || newSyrup == null) {
            throw new IllegalArgumentException("Baklava and syrup cannot be empty.");
        }
        this.baklava = baklava;
        this.newSyrup = newSyrup;
    }

    @Override
    public void execute() {
        oldSyrup = baklava.getBase().getSyrup();
        baklava.getBase().setSyrup(newSyrup);
        System.out.println("Syrup changed to " + newSyrup.getLabel() + ".");
    }

    @Override
    public void undo() {
        baklava.getBase().setSyrup(oldSyrup);
        System.out.println("Syrup changed back to " + oldSyrup.getLabel() + ".");
    }
}