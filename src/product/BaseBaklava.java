package product;

public abstract class BaseBaklava implements Baklava {
    private final String name;
    private final double basePrice;
    private BoxSize size;
    private Syrup syrup;                       // NEW

    protected BaseBaklava(String name, double basePrice) {
        if (basePrice <= 0) {
            throw new IllegalArgumentException("Base price must be greater than zero.");
        }
        this.name = name;
        this.basePrice = basePrice;
        this.size = BoxSize.SMALL;
        this.syrup = Syrup.SUGAR;              // NEW
    }

    public String getName() {
        return name;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public BoxSize getSize() {
        return size;
    }

    public void setSize(BoxSize size) {
        if (size == null) {
            throw new IllegalArgumentException("Please choose a box size.");
        }
        this.size = size;
    }

    public Syrup getSyrup() {                  // NEW
        return syrup;
    }

    public void setSyrup(Syrup syrup) {        // NEW
        if (syrup == null) {
            throw new IllegalArgumentException("Please choose a syrup.");
        }
        this.syrup = syrup;
    }

    @Override
    public double getPrice() {
        return basePrice * size.getPriceFactor() + syrup.getPrice();   // CHANGED
    }

    @Override
    public String getDescription() {
        return name + " (" + size.getPieces() + " pcs) with " + syrup.getLabel();   // CHANGED
    }

    public abstract String getFilling();

    public boolean allowsGoldLeaf() {
        return true;
    }
}