## Payment: Adapter pattern

We used the Adapter pattern because the external mobile wallet API (`MobileWalletApi`) does not match our app. Its method needs a phone number and an amount in tiyin, and it returns a String (`SUCCESS` or `REJECTED`), but our app expects every payment to be a `PaymentMethod` with `pay(Order)`. `MobileWalletAdapter` implements `PaymentMethod`, changes the order total from UZS to tiyin, calls the API, and turns a `REJECTED` answer into a `PaymentFailedException`. In this way we do not change the external class, and `Checkout` can use card, cash and mobile wallet in the same way.

## Notifications: Observer pattern

We used the Observer pattern so that `Order` can inform other parts of the app about status changes (`NEW`, `PAID`, `BAKING`, `READY` and `DELIVERED`) without knowing who they are. `ConsoleNotifier`, `SmsNotifier` and `KitchenDisplay` implement `OrderObserver`, and each one reacts in its own way. For example, the kitchen reacts only to `PAID`. When `setStatus()` is called, `Order` calls `update()` on every subscribed observer, and the customer can turn SMS off with `removeObserver`. Because of this, we can add new notifications later without changing the `Order` class.
