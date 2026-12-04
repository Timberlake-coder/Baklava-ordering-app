package product;

public class ClassicWalnutBaklava extends BaseBaklava {
    public ClassicWalnutBaklava() {
        super("Classic walnut baklava", 45000);
    }

    @Override
    public String getFilling() {
        return "walnut";
    }
}
