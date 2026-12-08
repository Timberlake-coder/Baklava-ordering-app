package decorator;

import product.Baklava;

public enum ToppingType {
    EXTRA_PISTACHIO("Extra pistachio"),
    CLOTTED_CREAM("Clotted cream"),
    ICE_CREAM_SCOOP("Ice cream scoop"),
    ROSE_WATER("Rose water"),
    GOLD_LEAF("Gold leaf");

    private final String name;

    ToppingType(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public Baklava wrap(Baklava baklava) {
        switch (this) {
            case EXTRA_PISTACHIO:
                return new ExtraPistachio(baklava);
            case CLOTTED_CREAM:
                return new ClottedCream(baklava);
            case ICE_CREAM_SCOOP:
                return new IceCreamScoop(baklava);
            case ROSE_WATER:
                return new RoseWater(baklava);
            default:
                return new GoldLeaf(baklava);
        }
    }
}