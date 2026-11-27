package ui;

import factory.BowlFactory;
import model.Bowl;
import order.Order;
import util.InputReader;

import java.util.List;
import java.util.Locale;

public class ConsoleMenu {

    private final List<BowlFactory> factories;
    private final InputReader input;
    private final Order order;

    public ConsoleMenu(List<BowlFactory> factories, InputReader input, Order order) {
        this.factories = factories;
        this.input = input;
        this.order = order;
    }

    public void start() {
        System.out.println("Welcome to Rice Bowl!");

        for (int i = 0; i < factories.size(); i++) {
            Bowl bowl = factories.get(i).createBowl();
            System.out.println((i + 1) + ". " + bowl.getDescription()
                    + " - " + String.format(Locale.US, "$%.2f", bowl.getPrice()));
        }
        System.out.println("0. Exit");

        int choice = input.readInt("Please choose a bowl: ", 0, factories.size());
        if (choice == 0) {
            System.out.println("Goodbye!");
            return;
        }

        order.chooseBowl(factories.get(choice - 1).createBowl());
    }
}
