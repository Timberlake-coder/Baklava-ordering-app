package order;

import exception.InvalidChoiceException;
import product.Baklava;

import java.util.ArrayList;
import java.util.List;

public class Cart {

    private static final int MAX_BOXES = 10;

    private List<Baklava> boxes;

    public Cart() {
        this.boxes = new ArrayList<Baklava>();
    }

    public void addBox(Baklava box) throws InvalidChoiceException {
        if (box == null) {
            throw new InvalidChoiceException("Please choose a baklava box first.");
        }
        if (boxes.size() >= MAX_BOXES) {
            throw new InvalidChoiceException("Sorry, your cart is full. "
                    + "You can order up to " + MAX_BOXES + " boxes.");
        }
        boxes.add(box);
    }

    public void removeBox(int number) throws InvalidChoiceException {
        if (boxes.isEmpty()) {
            throw new InvalidChoiceException("Your cart is empty.");
        }
        if (number < 1 || number > boxes.size()) {
            throw new InvalidChoiceException("Please enter a box number from 1 to "
                    + boxes.size() + ".");
        }
        boxes.remove(number - 1);
    }

    public double getTotal() {
        double total = 0;
        for (Baklava box : boxes) {
            total += box.getPrice();
        }
        return total;
    }

    public boolean isEmpty() {
        return boxes.isEmpty();
    }

    public List<Baklava> getBoxes() {
        return new ArrayList<Baklava>(boxes);
    }

    public void printCart() {
        if (boxes.isEmpty()) {
            System.out.println("Your cart is empty.");
            return;
        }
        System.out.println("Your cart:");
        for (int i = 0; i < boxes.size(); i++) {
            Baklava box = boxes.get(i);
            System.out.println((i + 1) + ". " + box.getDescription()
                    + " - " + formatPrice(box.getPrice()));
        }
        System.out.println("Total: " + formatPrice(getTotal()));
    }

    private String formatPrice(double price) {
        String digits = String.valueOf(Math.round(price));
        String result = "";
        int count = 0;
        for (int i = digits.length() - 1; i >= 0; i--) {
            result = digits.charAt(i) + result;
            count++;
            if (count % 3 == 0 && i > 0) {
                result = " " + result;
            }
        }
        return result + " UZS";
    }
}