package app;

import factory.BaklavaFactory;
import factory.BurmaBaklavaFactory;
import factory.ChocolateBaklavaFactory;
import factory.PistachioBaklavaFactory;
import factory.WalnutBaklavaFactory;
import observer.ConsoleNotifier;
import observer.KitchenDisplay;
import observer.OrderObserver;
import payment.MobileWalletApi;

import java.util.ArrayList;
import java.util.List;

public class Main {

    private static final long WALLET_BALANCE_IN_TIYIN = 50000000L;

    public static void main(String[] args) {
        List<BaklavaFactory> factories = new ArrayList<BaklavaFactory>();
        factories.add(new WalnutBaklavaFactory());
        factories.add(new PistachioBaklavaFactory());
        factories.add(new ChocolateBaklavaFactory());
        factories.add(new BurmaBaklavaFactory());

        List<OrderObserver> observers = new ArrayList<OrderObserver>();
        observers.add(new ConsoleNotifier());
        observers.add(new KitchenDisplay());

        MobileWalletApi walletApi = new MobileWalletApi(WALLET_BALANCE_IN_TIYIN);

        ConsoleMenu menu = new ConsoleMenu(new InputReader(), factories, observers, walletApi);
        menu.run();
    }
}
