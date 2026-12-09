# Baklava Ordering App

Module 5COSC018C (WIUT). A Java 17 console app, made in IntelliJ IDEA (module `App`).

This README, the class diagram (`class_diagram_19964.png`, editable copy `class_diagram.drawio`) and the git log screenshots (`git_log_19964_*.png`) are in the `src/resources` package.

## Product

This is a console app for ordering baklava. The customer picks a baklava and changes it: the box size, the syrup and the toppings. Then the customer puts the boxes in a cart, pays, and sees messages about the order. All prices are in UZS, for example 65 000 UZS.

## Features

- 4 baklava types: Classic walnut, Pistachio, Chocolate and Burma.
- 3 box sizes: 6, 12 and 24 pieces.
- 3 syrups: sugar, honey and sugar-free. Each box has one syrup.
- 5 toppings: extra pistachio, clotted cream, ice cream scoop, rose water and gold leaf. Gold leaf cannot go on chocolate baklava.
- The customer can undo the last change while making a box.
- Cart: up to 10 boxes, and the customer can add and remove boxes.
- Payment: by card, cash or mobile wallet. If the payment fails, the customer can try again.
- Receipt: after a successful payment, the app prints a receipt with the order number, the boxes, the total and the payment method.
- Order messages: the app tells the customer when the order is paid, baking, ready and delivered.
- Safe input: wrong input does not stop the program. The app shows a short message and asks again.

## Design

### How objects are created

**Singleton: `OrderNumberGenerator`**
- Where: `Order` gets its number (for example `BK-001`) from this class. There is only one object of it.
- Why: no two orders can get the same number.

**Factory Method: `BaklavaFactory`**
- Where: `BaklavaFactory` is an abstract class. Four factories (walnut, pistachio, chocolate and burma) extend it, and each one creates its own baklava.
- Why: the menu does not need to know which baklava class is created. To add a new baklava, we only add a new class and a new factory.

### Structural (how classes work together)

**Decorator: `ToppingDecorator`**
- Where: each topping wraps a baklava and adds its own text and price. `CustomBaklava` remembers the baklava with the toppings, so undo can remove the last topping.
- Why: toppings can be mixed in any way, and we do not need a new class for every mix.

**Adapter: `MobileWalletAdapter`**
- Where: the mobile wallet API works in a different way from our app. It needs a phone number and an amount in tiyin, and it answers with the text `SUCCESS` or `REJECTED`. Our app needs a `PaymentMethod` with `pay(Order)`. The adapter changes UZS to tiyin, calls the API, and throws a `PaymentFailedException` if the answer is `REJECTED`.
- Why: `Checkout` can use card, cash and mobile wallet in the same way, and we do not change the wallet API.

### Behavioural (how objects talk and act)

**Observer: `Order` and `OrderObserver`**
- Where: when the order status changes, `Order` tells `ConsoleNotifier`, `KitchenDisplay` and `SmsNotifier`. Each one reacts in its own way.
- Why: `Order` does not need to know who is listening. We can add a new notification without changing `Order`.

**Command: `Command` and `CustomizationHistory`**
- Where: `ChangeSizeCommand`, `ChangeSyrupCommand` and `AddToppingCommand` are commands. Each one saves the old value when it runs, and puts it back on undo. `CustomizationHistory` keeps the commands in an `ArrayList` and undoes the newest one first.
- Why: the menu does not need to know what each change does. We can add a new change by adding a new command.

## Git usernames and student IDs

The usernames below are the author names shown in the git log screenshots (`git_log_19964_*.png` in this folder).

| Member | Role | Git log username | Student ID |
|---|---|---|---|
| Ozodbek (lead) | Product, Factory Method, Singleton | Timberlake | 00019964 |
| Yoqutxon | Decorator, cart, order | Yoqutxon006 | 00019560 |
| Ravshan Khasanov | Payment, Adapter, Observer | Ravshan Khasanov | 00019010 |
| Noila | Console menu, Command (undo), README | noola20 | 00019743 |

## How to run

1. Install JDK 17 or newer.
2. Open the project folder in IntelliJ IDEA.
3. Set the project SDK to Java 17 or newer (File → Project Structure → Project). The language level is 17.
4. Open `src/app/Main.java` and click the green Run button next to `main`.
5. Follow the numbered menus in the console.

Without IntelliJ (Mac or Linux), run these two commands in the project folder:
```
javac --release 17 -d out $(find src -name "*.java")
java -cp out app.Main
```

## Assumptions

- Payments are fake. We do not use a real bank.
- A new card has 500 000 UZS. The mobile wallet also starts with 500 000 UZS.
- A card number has exactly 16 digits. The app shows only the last 4 digits.
- The price of a box is: base price × size factor + syrup + toppings.
- Undo works only while the customer is making a box. After the box is in the cart, the customer removes it and makes a new one.
- The cart holds up to 10 boxes.
- If the customer cancels a payment, the cart is saved. The next checkout gets a new order number.
- All messages are in English, and all prices are in UZS.
