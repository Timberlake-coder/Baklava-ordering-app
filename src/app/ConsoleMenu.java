package app;

import command.AddToppingCommand;
import command.ChangeSizeCommand;
import command.ChangeSyrupCommand;
import command.Command;
import command.CustomizationHistory;
import decorator.ToppingType;
import exception.InvalidChoiceException;
import factory.BaklavaFactory;
import observer.OrderObserver;
import observer.SmsNotifier;
import order.Cart;
import order.Order;
import order.OrderStatus;
import payment.Checkout;
import payment.MobileWalletApi;
import product.Baklava;
import product.BaseBaklava;
import product.BoxSize;
import product.CustomBaklava;
import product.Syrup;

import java.util.List;
import java.util.Locale;

public class ConsoleMenu {

    private InputReader reader;
    private List<BaklavaFactory> factories;
    private List<OrderObserver> observers;
    private Checkout paymentCheckout;
    private Cart cart;

    public ConsoleMenu(InputReader reader, List<BaklavaFactory> factories,
                       List<OrderObserver> observers, MobileWalletApi walletApi) {
        if (reader == null || factories == null || factories.isEmpty()
                || observers == null || walletApi == null) {
            throw new IllegalArgumentException("Menu is missing a required part.");
        }
        this.reader = reader;
        this.factories = factories;
        this.observers = observers;
        this.paymentCheckout = new Checkout(reader, walletApi);
    }

    // ---------- Main flow ----------

    public void run() {
        System.out.println("Welcome to our Baklava Shop!");
        do {
            runOrder();
        } while (reader.readYesNo("Would you like to make a new order?"));
        System.out.println("Thank you for visiting us. Goodbye!");
    }

    private void runOrder() {
        cart = new Cart();
        boolean ordering = true;
        while (ordering) {
            showCart();
            int choice = reader.readChoice(
                    "1. Add baklava\n2. Remove baklava\n3. Checkout\n4. Cancel order", 1, 4);
            ordering = handleCartChoice(choice);
        }
    }

    private boolean handleCartChoice(int choice) {
        switch (choice) {
            case 1:
                addBaklava();
                return true;
            case 2:
                removeBaklava();
                return true;
            case 3:
                return !checkout();
            default:
                System.out.println("Your order was cancelled.");
                return false;
        }
    }

    // ---------- Cart ----------

    private void showCart() {
        System.out.println();
        cart.printCart();
    }

    private void addBaklava() {
        BaklavaFactory factory = chooseFactory();
        CustomBaklava baklava = new CustomBaklava(factory.orderBaklava());
        customise(baklava);
        try {
            cart.addBox(baklava);
            System.out.println("Added to your cart.");
            showBox(baklava);
        } catch (InvalidChoiceException e) {
            System.out.println(e.getMessage());
        }
    }

    private void removeBaklava() {
        if (cart.isEmpty()) {
            System.out.println("There is nothing to remove.");
            return;
        }
        cart.printCart();
        int number = reader.readChoice("Which number do you want to remove?",
                1, cart.getBoxes().size());
        Baklava removed = cart.getBoxes().get(number - 1);
        try {
            cart.removeBox(number);
            System.out.println("Removed from your cart.");
            showBox(removed);
        } catch (InvalidChoiceException e) {
            System.out.println(e.getMessage());
        }
    }

    // ---------- Choosing and customising ----------

    private BaklavaFactory chooseFactory() {
        System.out.println("\nPlease choose your baklava:");
        for (int i = 0; i < factories.size(); i++) {
            BaseBaklava example = factories.get(i).createBaklava();
            System.out.println((i + 1) + ". " + describe(example));
        }
        int choice = reader.readChoice("Your choice:", 1, factories.size());
        return factories.get(choice - 1);
    }

    private void customise(CustomBaklava baklava) {
        CustomizationHistory history = new CustomizationHistory();
        boolean finished = false;
        while (!finished) {
            System.out.println();
            showBox(baklava);
            int choice = reader.readChoice("1. Change size\n2. Change syrup\n"
                    + "3. Add topping\n4. Undo last change\n5. Finish", 1, 5);
            finished = handleCustomChoice(choice, baklava, history);
        }
    }

    private boolean handleCustomChoice(int choice, CustomBaklava baklava,
                                       CustomizationHistory history) {
        switch (choice) {
            case 1:
                history.run(createSizeCommand(baklava));
                return false;
            case 2:
                history.run(createSyrupCommand(baklava));
                return false;
            case 3:
                addTopping(baklava, history);
                return false;
            case 4:
                history.undoLast();
                return false;
            default:
                return true;
        }
    }

    private void addTopping(CustomBaklava baklava, CustomizationHistory history) {
        try {
            history.run(createToppingCommand(baklava));
        } catch (InvalidChoiceException e) {
            System.out.println(e.getMessage());
        }
    }

    private Command createSizeCommand(CustomBaklava baklava) {
        BoxSize[] sizes = BoxSize.values();
        String[] labels = new String[sizes.length];
        for (int i = 0; i < sizes.length; i++) {
            labels[i] = sizes[i].getPieces() + " pieces";
        }
        int number = chooseFromList("Please choose a box size:", labels);
        return new ChangeSizeCommand(baklava, sizes[number - 1]);
    }

    private Command createSyrupCommand(CustomBaklava baklava) {
        Syrup[] syrups = Syrup.values();
        String[] labels = new String[syrups.length];
        for (int i = 0; i < syrups.length; i++) {
            labels[i] = syrups[i].getLabel() + " (+" + formatPrice(syrups[i].getPrice()) + ")";
        }
        int number = chooseFromList("Please choose a syrup:", labels);
        return new ChangeSyrupCommand(baklava, syrups[number - 1]);
    }

    private Command createToppingCommand(CustomBaklava baklava)
            throws InvalidChoiceException {
        ToppingType[] toppings = ToppingType.values();
        String[] labels = new String[toppings.length];
        for (int i = 0; i < toppings.length; i++) {
            labels[i] = toppings[i].getName();
        }
        int number = chooseFromList("Please choose a topping:", labels);
        return new AddToppingCommand(baklava, toppings[number - 1]);
    }

    private int chooseFromList(String title, String[] labels) {
        System.out.println(title);
        for (int i = 0; i < labels.length; i++) {
            System.out.println((i + 1) + ". " + labels[i]);
        }
        return reader.readChoice("Your choice:", 1, labels.length);
    }

    // ---------- Checkout, payment, status ----------

    private boolean checkout() {
        if (cart.isEmpty()) {
            System.out.println("Your cart is empty. Please add baklava first.");
            return false;
        }
        String name = reader.readText("Please enter your name:");
        String phone = reader.readPhone("Please enter your phone number (+998...):");
        Order order = createOrder();
        printSummary(order, name, phone);
        if (!paymentCheckout.checkout(order)) {
            System.out.println("Payment was not completed. Your cart is saved.");
            return false;
        }
        printReceipt(order, name, phone);
        finishOrder(order, phone);
        return true;
    }

    private Order createOrder() {
        Order order = new Order();
        for (Baklava box : cart.getBoxes()) {
            order.addItem(box);
        }
        return order;
    }

    private void printSummary(Order order, String name, String phone) {
        System.out.println("\n--- Order summary " + order.getId() + " ---");
        System.out.println("Customer: " + name + ", " + phone);
        List<Baklava> items = order.getItems();
        for (int i = 0; i < items.size(); i++) {
            System.out.println("Box " + (i + 1) + ":");
            showBox(items.get(i));
        }
        System.out.println("Total: " + formatPrice(order.getTotal()));
    }

    private void printReceipt(Order order, String name, String phone) {
        System.out.println("\n========== RECEIPT ==========");
        System.out.println("Order: " + order.getId());
        System.out.println("Customer: " + name + ", " + phone);
        List<Baklava> items = order.getItems();
        for (int i = 0; i < items.size(); i++) {
            System.out.println((i + 1) + ". " + describe(items.get(i)));
        }
        System.out.println("Total paid: " + formatPrice(order.getTotal()));
        System.out.println("Paid by: " + paymentCheckout.getPaidWith());
        System.out.println("Thank you for your order!");
        System.out.println("=============================\n");
    }

    private void finishOrder(Order order, String phone) {
        for (OrderObserver observer : observers) {
            order.addObserver(observer);
        }
        order.addObserver(new SmsNotifier(phone));
        order.setStatus(OrderStatus.PAID);
        order.setStatus(OrderStatus.BAKING);
        order.setStatus(OrderStatus.READY);
        order.setStatus(OrderStatus.DELIVERED);
    }

    // ---------- Helpers ----------

    private void showBox(Baklava item) {
        System.out.println("Your box: " + item.getDescription());
        System.out.println("Price: " + formatPrice(item.getPrice()));
    }

    private String describe(Baklava baklava) {
        return baklava.getDescription() + " - " + formatPrice(baklava.getPrice());
    }

    private String formatPrice(double amount) {
        return String.format(Locale.US, "%,.0f", amount).replace(',', ' ') + " UZS";
    }
}