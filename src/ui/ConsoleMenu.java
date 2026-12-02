package ui;

import decorator.AvocadoTopping;
import decorator.CustomizationRules;
import decorator.EdamameTopping;
import decorator.EggTopping;
import decorator.KimchiTopping;
import decorator.LargeSize;
import decorator.MediumSize;
import decorator.NoriTopping;
import decorator.SmallSize;
import decorator.SoySauce;
import decorator.SpicyMayoSauce;
import decorator.TeriyakiSauce;
import factory.BowlFactory;
import model.Bowl;
import model.CustomizationCategory;
import order.Order;
import payment.CardPayment;
import payment.CashPayment;
import payment.EWalletPayment;
import payment.PaymentMethod;
import payment.PaymentResult;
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
            showSummary();
            processPayment();
        }
    }

    private void processPayment() {
        if (!input.confirm("Do you want to pay now?")) {
            order.cancel();
            return;
        }
        while (true) {
            PaymentResult result = order.confirm(choosePayment());
            System.out.println(result.getMessage());
            if (result.isSuccess()) {
                System.out.println("Enjoy your meal!");
                return;
            }
            if (!input.confirm("Do you want to try again?")) {
                order.cancel();
                return;
            }
        }
    }

    private void showSummary() {
        Bowl bowl = order.getBowl();
        System.out.println("Your order:");
        System.out.println(bowl.getDescription());
        System.out.println("Total: " + String.format(Locale.US, "$%.2f", bowl.getPrice()));
    }

    private PaymentMethod choosePayment() {
        System.out.println("1. Card");
        System.out.println("2. Cash");
        System.out.println("3. E-wallet");

        int choice = input.readInt("Please choose a payment method: ", 1, 3);
        if (choice == 1) {
            String number = input.readLine("Please enter your card number: ");
            return new CardPayment(number);
        }
        if (choice == 2) {
            int amount = input.readInt("Please enter the cash amount in whole dollars: ", 0, 1000);
            return new CashPayment(amount);
        }
        String code = input.readLine("Please enter your 6-digit code: ");
        return new EWalletPayment(code);
    }

    private void customize() {
        boolean finished = false;
        while (!finished) {
            System.out.println("Customize your bowl:");
            System.out.println("1. Add a sauce");
            System.out.println("2. Choose a size");
            System.out.println("3. Add a topping");
            System.out.println("4. Undo last customization");
            System.out.println("5. Finish");

            int choice = input.readInt("Please choose an option: ", 1, 5);
            if (choice == 1) {
                addSauce();
            } else if (choice == 2) {
                chooseSize();
            } else if (choice == 3) {
                addToppings();
            } else if (choice == 4) {
                if (!order.undoLast()) {
                    System.out.println("There is nothing to undo yet.");
                }
            } else {
                finished = true;
            }
        }
    }

    private void addToppings() {
        boolean done = false;
        while (!done) {
            System.out.println("1. Egg");
            System.out.println("2. Avocado");
            System.out.println("3. Kimchi");
            System.out.println("4. Edamame");
            System.out.println("5. Nori");
            System.out.println("0. Done with toppings");

            int choice = input.readInt("Please choose a topping: ", 0, 5);
            if (choice == 1) {
                order.applyCustomization(new EggTopping(order.getBowl()));
            } else if (choice == 2) {
                order.applyCustomization(new AvocadoTopping(order.getBowl()));
            } else if (choice == 3) {
                order.applyCustomization(new KimchiTopping(order.getBowl()));
            } else if (choice == 4) {
                order.applyCustomization(new EdamameTopping(order.getBowl()));
            } else if (choice == 5) {
                order.applyCustomization(new NoriTopping(order.getBowl()));
            } else {
                done = true;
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
