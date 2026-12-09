# Rice Bowl Ordering

A Java console application for ordering a rice bowl with customizations.
Coursework for Object Oriented Programming (5COSC018C), Assessment 2.

## 1. Product type

**Rice bowl.** The customer chooses one of three bowls, customizes it with a sauce, a size and toppings, can undo the last change, and pays with a simulated payment method.

## 2. Main features

- **Three bowls to choose from:** Chicken Teriyaki Bowl ($8.50), Beef Bulgogi Bowl ($10.00), Tofu Veggie Bowl ($7.50).
- **Customizations**, each of which changes the description and the price:
  - Sauce (only one): Soy sauce (+$0.30), Spicy mayo sauce (+$0.50), Teriyaki sauce (+$0.40).
  - Size (only one): Small (+$0.00), Medium (+$1.50), Large (+$3.00).
  - Toppings (any number): Egg (+$1.00), Avocado (+$1.50), Kimchi (+$0.80), Edamame (+$1.00), Nori (+$0.50).
- **Mutually exclusive customizations:** a bowl can have only one sauce and one size. A second attempt is rejected with a polite message. Toppings can be added as many times as the customer wants.
- **Undo the last customization**, which can be repeated until the bowl is back to the plain one.
- **Notifications** after every important event (bowl chosen, customization applied, customization undone, order placed, order cancelled). Each notification shows the message, the current bowl and the total price. When the order is placed, the kitchen also gets a ticket without prices.
- **Payment imitation** (nothing is stored or sent anywhere):
  - Card: 16 digits (spaces are allowed).
  - Cash: a whole number of dollars from 0 to 1000; the change is shown.
  - E-wallet: a 6-digit confirmation code.
  - If a payment fails, the customer can try again or cancel the order.
- **Order states:** DRAFT, PLACED, CANCELLED. A placed or cancelled order can no longer be changed.
- **Safe input:** wrong or empty input never crashes the program. The customer is simply asked again.

## 3. Design patterns

### Creational: Factory Method

`BowlFactory` is the creator interface with the method `createBowl()`. `ChickenTeriyakiFactory`, `BeefBulgogiFactory` and `TofuVeggieFactory` create the concrete bowls.

**Why:** the menu works only with `BowlFactory` and `Bowl`, so it does not know which concrete bowl it gets. A new bowl is added by writing one bowl class and one factory and adding the factory to the list in `Main`. The menu code stays the same.

### Structural: Decorator

`BowlDecorator` implements `Bowl` and wraps another `Bowl`. Every sauce, size and topping (`SoySauce`, `MediumSize`, `EggTopping`, and so on) is a decorator that adds its label to the description and its price to the total.

**Why:** the customer can combine sauces, sizes and toppings in many ways. With inheritance this would need a separate class for every combination. With decorators each customization is one small class, and they can be stacked in any order. The wrapped bowl is never changed, so undo just goes back to the previous bowl. `hasCategory()` goes through the whole chain, which `CustomizationRules` uses to allow only one sauce and one size.

### Behavioral: Observer

`Order` is the subject. It keeps a list of `OrderObserver` objects and sends them an `OrderEvent` after every event. `ConsoleNotifier` prints a notification for every event. `KitchenDisplay` reacts only to `ORDER_PLACED` and prints the kitchen ticket.

**Why:** `Order` does not need to know who is notified or how. A new kind of notification (for example, a log file or an SMS) is a new observer added in `Main`. `Order` is not changed.

## 4. OOP principles

- **Encapsulation:** all fields are private. They are read through getters and changed only through methods such as `Order.applyCustomization()`.
- **Inheritance:** `ChickenTeriyakiBowl`, `BeefBulgogiBowl` and `TofuVeggieBowl` extend `RiceBowl`. All sauces, sizes and toppings extend `BowlDecorator`.
- **Abstraction:** `Bowl`, `BowlFactory`, `PaymentMethod` and `OrderObserver` are the contracts. `Order` and `ConsoleMenu` work with them and not with concrete classes.
- **Polymorphism:** a single `Bowl` variable can hold a plain bowl or a bowl wrapped in several decorators, and `getPrice()` always does the right thing. In the same way `PaymentMethod` can be a card, cash or an e-wallet, and `OrderObserver` can be any notifier.

## 5. Project structure

```
src/
  Main.java            launcher
  model/               Bowl, RiceBowl, three concrete bowls, CustomizationCategory
  factory/             BowlFactory and three factories
  decorator/           BowlDecorator, sauces, sizes, toppings, CustomizationRules
  observer/            OrderObserver, OrderEvent, EventType, ConsoleNotifier, KitchenDisplay
  order/               Order, OrderStatus
  payment/             PaymentMethod, PaymentResult, CardPayment, CashPayment, EWalletPayment
  util/                InputReader
  ui/                  ConsoleMenu
  resources/           README, class diagram, git log screenshots
```

## 6. How to run

1. Open the project in IntelliJ IDEA (JDK 11 or newer). No Maven, Gradle or external libraries are needed.
2. Run `Main` from `src/Main.java`.
3. Type the numbers shown in the menus into the console and press Enter.

Example (shortened):

```
Welcome to Rice Bowl!
1. Chicken Teriyaki Bowl - $8.50
2. Beef Bulgogi Bowl - $10.00
3. Tofu Veggie Bowl - $7.50
0. Exit
Please choose a bowl: 1
[Notification] You chose Chicken Teriyaki Bowl.
  Your bowl: Chicken Teriyaki Bowl
  Total: $8.50

Customize your bowl:
1. Add a sauce
2. Choose a size
3. Add a topping
4. Undo last customization
5. Finish
Please choose an option: 1
...
Please choose a sauce: 1
[Notification] Your bowl has been updated.
  Your bowl: Chicken Teriyaki Bowl + Soy sauce
  Total: $8.80
```

## 7. Team and Git log usernames

| Git username | Student name | Student ID | Main parts |
|---|---|---|---|
| `zarinalimova` | Zarina Alimova | 21598 | `model`, `factory`, `decorator`, `ui`, class diagram, final `Main` |
| `rukhshonanuriddinovaa-sketch` | Rukhshona Nuriddinova | 21623 | repository setup, `observer`, `order`, `payment`, `util` |

The Git log screenshots are in `src/resources/` (`git_log_21598_1`, `git_log_21623_2`, ...). The class diagram is `src/resources/class_diagram_21598` and `src/resources/class_diagram_21623`.

Our GitHub repository: https://github.com/zarinalimova/RiceBowl

## 8. Notes and assumptions

- One order is handled per program run. After the payment succeeds, or the order is cancelled, the program ends.
- All prices are in US dollars.
- Customizations can only be added while the order is a draft. After the order is placed or cancelled nothing can be changed.
- If the customer answers "no" to "Do you want to pay now?", the order is cancelled.
- Payments are only simulated. A card number is valid if it has 16 digits, and an e-wallet code is valid if it has 6 digits. No real data is processed or kept.
- AI (Claude Code) was used in small, separate steps by each team member. The chat exports are submitted separately.
