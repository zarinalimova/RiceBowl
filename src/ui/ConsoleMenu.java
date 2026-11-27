package ui;

import decorator.CustomizationRules;
import decorator.LargeSize;
import decorator.MediumSize;
import decorator.SmallSize;
import decorator.SoySauce;
import decorator.SpicyMayoSauce;
import decorator.TeriyakiSauce;
import factory.BowlFactory;
import model.Bowl;
import model.CustomizationCategory;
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

        if (order.chooseBowl(factories.get(choice - 1).createBowl())) {
            customize();
        }
    }

    private void customize() {
        boolean finished = false;
        while (!finished) {
            System.out.println("Customize your bowl:");
            System.out.println("1. Add a sauce");
            System.out.println("2. Choose a size");
            System.out.println("3. Finish");

            int choice = input.readInt("Please choose an option: ", 1, 3);
            if (choice == 1) {
                addSauce();
            } else if (choice == 2) {
                chooseSize();
            } else {
                finished = true;
            }
        }
    }

    private void addSauce() {
        if (!CustomizationRules.canApply(order.getBowl(), CustomizationCategory.SAUCE)) {
            System.out.println(CustomizationRules.getRejectionMessage(CustomizationCategory.SAUCE));
            return;
        }

        System.out.println("1. Soy sauce");
        System.out.println("2. Spicy mayo sauce");
        System.out.println("3. Teriyaki sauce");
        System.out.println("0. Back");

        int choice = input.readInt("Please choose a sauce: ", 0, 3);
        if (choice == 1) {
            order.applyCustomization(new SoySauce(order.getBowl()));
        } else if (choice == 2) {
            order.applyCustomization(new SpicyMayoSauce(order.getBowl()));
        } else if (choice == 3) {
            order.applyCustomization(new TeriyakiSauce(order.getBowl()));
        }
    }

    private void chooseSize() {
        if (!CustomizationRules.canApply(order.getBowl(), CustomizationCategory.SIZE)) {
            System.out.println(CustomizationRules.getRejectionMessage(CustomizationCategory.SIZE));
            return;
        }

        System.out.println("1. Small size");
        System.out.println("2. Medium size");
        System.out.println("3. Large size");
        System.out.println("0. Back");

        int choice = input.readInt("Please choose a size: ", 0, 3);
        if (choice == 1) {
            order.applyCustomization(new SmallSize(order.getBowl()));
        } else if (choice == 2) {
            order.applyCustomization(new MediumSize(order.getBowl()));
        } else if (choice == 3) {
            order.applyCustomization(new LargeSize(order.getBowl()));
        }
    }
}
