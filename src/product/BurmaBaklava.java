package product;

public class BurmaBaklava extends BaseBaklava {
    public BurmaBaklava() {
        super("Burma baklava", 70000);
    }

    @Override
    public String getFilling() {
        return "pistachio";
    }

    @Override
    public String getDescription() {
        return super.getDescription() + ", rolled";
    }
}
