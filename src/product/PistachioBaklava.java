package product;

public class PistachioBaklava extends BaseBaklava {
    public PistachioBaklava() {
        super("Pistachio baklava", 65000);
    }

    @Override
    public String getFilling() {
        return "pistachio";
    }
}
