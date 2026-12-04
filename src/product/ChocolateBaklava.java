package product;

public class ChocolateBaklava extends BaseBaklava {
    public ChocolateBaklava() {
        super("Chocolate baklava", 55000);
    }

    @Override
    public String getFilling() {
        return "chocolate";
    }

    @Override
    public boolean allowsGoldLeaf() {
        return false;
    }
}
