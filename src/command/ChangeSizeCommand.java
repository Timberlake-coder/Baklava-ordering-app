package command;

import product.BoxSize;
import product.CustomBaklava;

public class ChangeSizeCommand implements Command {

    private CustomBaklava baklava;
    private BoxSize newSize;
    private BoxSize oldSize;

    public ChangeSizeCommand(CustomBaklava baklava, BoxSize newSize) {
        if (baklava == null || newSize == null) {
            throw new IllegalArgumentException("Baklava and size cannot be empty.");
        }
        this.baklava = baklava;
        this.newSize = newSize;
    }

    @Override
    public void execute() {
        oldSize = baklava.getBase().getSize();
        baklava.getBase().setSize(newSize);
        System.out.println("Box size changed to " + newSize.getPieces() + " pieces.");
    }

    @Override
    public void undo() {
        baklava.getBase().setSize(oldSize);
        System.out.println("Box size changed back to " + oldSize.getPieces() + " pieces.");
    }
}