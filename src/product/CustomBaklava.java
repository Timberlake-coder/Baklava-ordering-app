package product;

public class CustomBaklava implements Baklava {

    private BaseBaklava base;
    private Baklava decorated;

    public CustomBaklava(BaseBaklava base) {
        if (base == null) {
            throw new IllegalArgumentException("Base baklava cannot be empty.");
        }
        this.base = base;
        this.decorated = base;
    }

    public BaseBaklava getBase() {
        return base;
    }

    public Baklava getDecorated() {
        return decorated;
    }

    public void setDecorated(Baklava decorated) {
        if (decorated == null) {
            throw new IllegalArgumentException("Baklava cannot be empty.");
        }
        this.decorated = decorated;
    }

    @Override
    public String getDescription() {
        return decorated.getDescription();
    }

    @Override
    public double getPrice() {
        return decorated.getPrice();
    }
}
