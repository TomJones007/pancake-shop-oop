# Stack House – Custom Pancake Ordering (Java console application)

**Course:** Object Oriented Programming 5COSC018C – Assessment 2
**Group:** 36 / Pancake
**Chosen product type:** **Pancakes** (a pancake shop called *Stack House*, where the customer picks a type of pancake and customises it with toppings)

---

## 1. Short description

Stack House is a console application for ordering custom pancakes. The customer enters their name, chooses a type of pancake, adds toppings (the price and a notification update after every change), and then pays for or cancels the order. Payment is only imitated; no real money or card data is used.

The program starts from `com.pancakeshop.Main` (`public static void main(String[] args)`).

## 2. Main features

- **Three pancake types**, each with its own batter and price:
  | Pancake | Pieces | Base price | Specific detail |
  |---|---|---|---|
  | Classic | 4 | $5.50 | buttermilk batter |
  | Buckwheat | 4 | $6.50 | gluten-free buckwheat batter |
  | Protein | 3 | $7.50 | 25 g protein batter |
- **Six toppings**, each with its own price: maple syrup ($0.80), honey ($0.70), chocolate sauce ($1.00), berries ($1.50), banana ($1.00), whipped cream ($0.90).
- **Mutually exclusive customisations:** only one syrup or sauce (maple syrup, honey or chocolate sauce) is allowed per order, and the same topping cannot be added twice. Toppings that cannot be added are marked "(not available)" in the menu.
- **Undo the last topping** at any time, as many times as there are toppings.
- **Live price and description** of the pancakes are shown after every change.
- **Notifications** after the order is created, after each topping is added or removed, after payment, after a declined payment and after cancellation. The customer chooses at the start how to be notified: **on the screen** or **by SMS** (simulated; a phone number with 7–15 digits is required).
- **Multiple orders** one after another in the same session (order numbers `ORD-001`, `ORD-002`, …).
- **Payment imitation** with three methods:
  - *Bank card* – card number (12–19 digits), holder name and a simulated card balance; the card is declined if the balance is too small.
  - *Cash* – the amount handed over; the change is calculated, or the payment is declined if it is not enough.
  - *Loyalty points* – 10 points = $1.00; the payment is declined if there are not enough points.
  - If a payment is declined, the customer can try another method or cancel the order.
- **Order status** (`NEW`, `PAID`, `CANCELLED`); a paid or cancelled order cannot be paid or cancelled again.
- **Input validation:** every menu and amount is checked and asked again when it is wrong, so wrong input does not crash the program.

## 3. Design patterns

### Creational – Factory Method (`PancakeMaker`)
- **Where:** `product.PancakeMaker` (abstract creator with `createPancake()`), and the concrete creators `ClassicPancakeMaker`, `BuckwheatPancakeMaker`, `ProteinPancakeMaker`. Each creates its own product (`ClassicPancake`, `BuckwheatPancake`, `ProteinPancake`).
- **Why:** the shop must offer several pancake types that are created in different ways (different name, price, number of pieces and recipe details). With the Factory Method, `PancakeShopApp` works only with the abstract `PancakeMaker` and the `Pancake` it returns, so it never uses `new ClassicPancake(...)` and does not know the concrete classes. A new pancake type is added by writing one new pancake class and one new maker, and by adding the maker to the list in `Main`; the menu and the ordering code stay unchanged (Open/Closed principle). `getMenuLine()` in the base maker builds the menu text for every type in the same way.

### Structural – Decorator (`ToppingDecorator`)
- **Where:** `product.PancakeComponent` (common interface), `product.Pancake` (the component being decorated), `topping.ToppingDecorator` (abstract decorator), `topping.SyrupDecorator` (a group of decorators for syrups and sauces) and the concrete decorators `MapleSyrup`, `Honey`, `ChocolateSauce`, `Berries`, `Banana`, `WhippedCream`. `topping.ToppingMenu` creates the decorators by menu number.
- **Why:** toppings can be combined freely, so creating one class for every combination ("ClassicWithHoneyAndBanana", …) would produce a huge number of classes. A decorator wraps a `PancakeComponent` and adds its own name and price to the wrapped object (`getDescription()` and `getPrice()` call the wrapped object and add to the result). Any number of toppings can be stacked at run time, the price and description are always correct, and a new topping is just one new small class.

### Behavioural – Command (`Command`)
- **Where:** `command.Command` (interface with `execute()`, `undo()`, `getDescription()`), `command.AddToppingCommand` (concrete command), `command.OrderEditor` (invoker that keeps the history stack and decides which toppings are allowed).
- **Why:** adding a topping is an action that must be possible to reverse. Each change is wrapped in a command object and stored in a history (`Deque`). Undo takes the last command and calls `undo()`, which restores the previous state of the order (the pancake wrapped one level less). The user interface does not need to know how a topping is added or removed, and the editor can be extended with other commands later. `OrderEditor` also checks the exclusion rules (one syrup, no repeats) and sends the notifications.

## 4. OOP principles used

- **Encapsulation:** all fields are `private` (or `protected` only for `ToppingDecorator.decorated`) and are accessed through getters/setters. Setters validate data, e.g. `Pancake.setName/setBasePrice/setPieces`, `ProteinPancake.setProteinGrams` throw `IllegalArgumentException` for wrong values.
- **Inheritance:** `Pancake` → `ClassicPancake`, `BuckwheatPancake`, `ProteinPancake` (shared name, price and pieces); `ToppingDecorator` → `SyrupDecorator` → `MapleSyrup`, `Honey`, `ChocolateSauce`, and `ToppingDecorator` → `Berries`, `Banana`, `WhippedCream`; `PancakeMaker` → three makers.
- **Abstraction:** interfaces `PancakeComponent`, `Payable`, `Notifier`, `Command` and abstract classes `Pancake`, `PancakeMaker`, `ToppingDecorator`, `SyrupDecorator`. `Order` works with `PancakeComponent` and `Payable`; `OrderEditor` and `PancakeShopApp` work with `Notifier`, so they do not depend on concrete classes.
- **Polymorphism:** one `PancakeComponent` reference holds either a pancake or a pancake wrapped in several toppings and `getPrice()` / `getDescription()` behave correctly in each case; one `Payable` variable pays with a card, cash or points; one `Notifier` variable sends to the screen or by SMS; one `PancakeMaker` variable creates different pancakes.

## 5. Project structure

```
src/
├── com/pancakeshop/
│   ├── Main.java                     launcher, chooses the notifier, creates the makers
│   ├── product/                      PancakeComponent, Pancake, Classic/Buckwheat/ProteinPancake,
│   │                                 PancakeMaker, Classic/Buckwheat/ProteinPancakeMaker
│   ├── topping/                      ToppingDecorator, SyrupDecorator, MapleSyrup, Honey,
│   │                                 ChocolateSauce, Berries, Banana, WhippedCream, ToppingMenu
│   ├── command/                      Command, AddToppingCommand, OrderEditor
│   ├── order/                        Order, OrderStatus
│   ├── payment/                      Payable, CardPayment, CashPayment, LoyaltyPointsPayment
│   ├── notification/                 Notifier, ConsoleNotifier, SmsNotifier
│   ├── ui/                           PancakeShopApp (menus, checkout), InputReader (safe input)
│   └── util/                         Money (rounding and $ formatting)
└── resources/                        README.md, class diagram, Git log screenshots
```

## 6. Class diagram

The diagram is saved in this folder as `class_diagram_21095_20857_21447.png` (editable version: `class_diagram.drawio`).

![Class diagram](class_diagram_21095_20857_21447.png)

## 7. How to run

Requirements: **Java 11 or newer** (the code uses `String.isBlank()`).

- **IntelliJ IDEA:** open the project, run `com.pancakeshop.Main`.
- **Command line** (from the project folder):
  ```
  javac -d out $(find src -name "*.java")
  java -cp out com.pancakeshop.Main
  ```

## 8. Git log usernames and student IDs

| Student ID | GitHub username | Part of the project |
|---|---|---|
| **21095** | `TomJones007` | Part A – product and base of the project |
| **20857** | `1behzod` | Part B – customisation of the pancake |
| **21447** | `padel-cyber` | Part C – order, payment and user interface |

Contribution (from the Group Contribution Report): 21095 – 34 %, 20857 – 33 %, 21447 – 33 %.

**Who did what**

- **21095 (TomJones007):** package `product` (`PancakeComponent`, `Pancake`, `ClassicPancake`, `BuckwheatPancake`, `ProteinPancake`); Factory Method (`PancakeMaker` and its three makers); `util.Money`, `ui.InputReader`, `Main`; the UML class diagram; this README.
- **20857 (1behzod):** Decorator pattern (`ToppingDecorator`, `SyrupDecorator`, `MapleSyrup`, `Honey`, `ChocolateSauce`, `Berries`, `Banana`, `WhippedCream`, `ToppingMenu`); Command pattern (`Command`, `AddToppingCommand`, `OrderEditor`); undo of the last customisation and mutually exclusive toppings.
- **21447 (padel-cyber):** package `order` (`Order`, `OrderStatus`); package `payment` (`Payable`, `CardPayment`, `CashPayment`, `LoyaltyPointsPayment`); package `notification` (`Notifier`, `ConsoleNotifier`, `SmsNotifier`); `ui.PancakeShopApp` (console menu, checkout and payment imitation).

## 9. Git log screenshots

The screenshots of the Git log are in this folder (`src/resources`). In them, commits can be matched to students with the table in section 8:

- `git_log_21095_20857_21447_1`, `git_log_21095_20857_21447_2`, … – Git log of the shared repository (commits of TomJones007, 1behzod and padel-cyber).

## 10. Additional notes and assumptions

- The application is **only a simulation**: no real payment or SMS is sent. Use any made-up card number with 12–19 digits (for example `4111 1111 1111 1111`) and any made-up balance. A phone number for the SMS notification only needs 7–15 digits (for example `+998901234567`); the "SMS" is printed on the screen.
- All prices are in US dollars and rounded to cents.
- Loyalty points: 10 points = $1.00; the number of points is rounded up to cover the price. Points entered by the customer are not stored between orders.
- The customer's name is entered once at the start and used for all orders of the session.
- The order is created together with the chosen pancakes, so the first notification already contains the base price. Toppings can be changed only before the customer chooses to pay or cancel.
- If the input is closed (for example Ctrl+D), the program ends politely with a goodbye message.
- Everything is held in memory; orders are not saved after the program is closed.
