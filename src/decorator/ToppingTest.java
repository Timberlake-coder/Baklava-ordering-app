package decorator;

import product.Baklava;
import product.PistachioBaklava;

public class ToppingTest {

    public static void main(String[] args) {
        Baklava baklava = new PistachioBaklava();
        print(baklava);

        baklava = new ExtraPistachio(baklava);
        baklava = new RoseWater(baklava);
        print(baklava);
    }

    private static void print(Baklava baklava) {
        String price = String.format("%,d", (int) baklava.getPrice()).replace(',', ' ');
        System.out.println(baklava.getDescription());
        System.out.println("Price: " + price + " UZS");
    }
}