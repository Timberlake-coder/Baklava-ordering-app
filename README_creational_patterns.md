## Creational pattern: Singleton

We used the Singleton pattern in `OrderNumberGenerator` (package `order`) because every baklava order needs its own number, such as BK-001 and BK-002. The class has a private constructor, a private static `instance` field and a static `getInstance()` method that creates the only object the first time it is needed. Every new `Order` gets its number from `OrderNumberGenerator.getInstance().nextOrderId()`, so all orders share one counter and two orders can never get the same number. If each order made its own generator, every order would be BK-001.

## Creational pattern: Factory Method

We used the Factory Method pattern in the abstract class `BaklavaFactory` (package `factory`), which has the abstract method `createBaklava()` and the method `orderBaklava()` that calls it. Each kind of baklava has its own creator: `WalnutBaklavaFactory`, `PistachioBaklavaFactory`, `ChocolateBaklavaFactory` and `BurmaBaklavaFactory` override `createBaklava()` and return their own baklava. The menu (`ConsoleMenu`) only works with `BaklavaFactory` and `BaseBaklava`, so it never writes `new PistachioBaklava()` and does not need to know which baklava class it gets. To add a new baklava, for example a hazelnut one, we only add a new baklava class and a new factory, and the menu stays the same.
