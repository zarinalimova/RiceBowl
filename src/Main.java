import factory.BeefBulgogiFactory;
import factory.BowlFactory;
import factory.ChickenTeriyakiFactory;
import factory.TofuVeggieFactory;
import observer.ConsoleNotifier;
import observer.KitchenDisplay;
import order.Order;
import ui.ConsoleMenu;
import util.InputReader;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        List<BowlFactory> factories = new ArrayList<>();
        factories.add(new ChickenTeriyakiFactory());
        factories.add(new BeefBulgogiFactory());
        factories.add(new TofuVeggieFactory());

        Order order = new Order();
        order.addObserver(new ConsoleNotifier());
        order.addObserver(new KitchenDisplay());

        InputReader input = new InputReader(new Scanner(System.in));
        ConsoleMenu menu = new ConsoleMenu(factories, input, order);
        menu.start();
    }
}
