package com.pancakeshop.ui;

import com.pancakeshop.command.OrderEditor;
import com.pancakeshop.notification.Notifier;
import com.pancakeshop.order.Order;
import com.pancakeshop.payment.CardPayment;
import com.pancakeshop.payment.CashPayment;
import com.pancakeshop.payment.LoyaltyPointsPayment;
import com.pancakeshop.payment.Payable;
import com.pancakeshop.product.PancakeMaker;
import com.pancakeshop.topping.ToppingDecorator;
import com.pancakeshop.topping.ToppingMenu;
import com.pancakeshop.util.Money;

import java.util.ArrayList;

public class PancakeShopApp {

    private InputReader input;
    private Notifier notifier;
    private ArrayList<PancakeMaker> makers;
    private int orderCounter = 0;

    public PancakeShopApp(InputReader input, Notifier notifier, ArrayList<PancakeMaker> makers) {
        this.input = input;
        this.notifier = notifier;
        this.makers = makers;
    }

    public void run() {
        System.out.println("=== Stack House: custom pancakes ===");
        String name = "";
        while (name.isEmpty()) {
            name = input.readLine("Your name: ");
            if (name.isEmpty()) {
                System.out.println("The name must not be empty.");
            }
        }

        boolean running = true;
        while (running) {
            System.out.println();
            System.out.println("Main menu");
            System.out.println("  1. Order pancakes");
            System.out.println("  2. Exit");
            int choice = input.readInt("Choose: ", 1, 2);
            if (choice == 1) {
                orderPancakes(name);
            } else {
                running = false;
            }
        }
        System.out.println("Thank you for visiting Stack House!");
    }

    private void orderPancakes(String customerName) {
        System.out.println();
        System.out.println("Choose your pancakes:");
        for (int i = 0; i < makers.size(); i++) {
            System.out.println("  " + (i + 1) + ". " + makers.get(i).getMenuLine());
        }
        int choice = input.readInt("Choose: ", 1, makers.size());
        PancakeMaker maker = makers.get(choice - 1);

        orderCounter++;
        String orderId = String.format("ORD-%03d", orderCounter);
        Order order = new Order(orderId, customerName, maker.createPancake());
        notifier.send("Order " + orderId + " created for " + customerName
                + ". Total: " + Money.format(order.getTotal()));

        customise(order);

        checkout(order);
    }

    private void customise(Order order) {
        OrderEditor editor = new OrderEditor(order, notifier);
        int undoNumber = ToppingMenu.COUNT + 1;
        boolean done = false;
        while (!done) {
            System.out.println();
            System.out.println("Your pancakes: " + order.getItem().getDescription());
            System.out.println("Price so far: " + Money.format(order.getTotal()));
            System.out.println("Add a topping:");
            for (int i = 1; i <= ToppingMenu.COUNT; i++) {
                ToppingDecorator topping = ToppingMenu.create(i, order.getItem());
                String line = "  " + i + ". " + topping.getToppingName() + " +" + Money.format(topping.getToppingPrice());
                if (!editor.canAdd(i)) {
                    line = line + "  (not available)";
                }
                System.out.println(line);
            }
            System.out.println("  " + undoNumber + ". Undo last topping (" + editor.getLastDescription() + ")");
            System.out.println("  0. Done");

            int choice = input.readInt("Choose (0 = done): ", 0, undoNumber);
            if (choice == 0) {
                done = true;
            } else if (choice == undoNumber) {
                editor.undo();
            } else {
                String problem = editor.addTopping(choice);
                if (problem != null) {
                    System.out.println(problem);
                }
            }
        }
    }

    private void checkout(Order order) {
        order.printSummary();
        System.out.println();
        System.out.println("  1. Pay and place the order");
        System.out.println("  2. Cancel the order");
        int choice = input.readInt("Choose: ", 1, 2);
        if (choice == 2) {
            order.cancel();
            notifier.send("Order " + order.getOrderId() + " was cancelled.");
            return;
        }

        while (order.isOpen()) {
            Payable method = choosePayment(order.getTotal());
            if (order.pay(method)) {
                notifier.send("Order " + order.getOrderId() + " is paid. Your pancakes are being prepared!");
            } else {
                notifier.send("Payment for order " + order.getOrderId() + " was declined.");
                if (!input.readYesNo("Try another payment method? (y/n): ")) {
                    order.cancel();
                    notifier.send("Order " + order.getOrderId() + " was cancelled.");
                }
            }
        }
    }

    private Payable choosePayment(double total) {
        System.out.println();
        System.out.println("Total to pay: " + Money.format(total));
        System.out.println("Pay with:");
        System.out.println("  1. Bank card");
        System.out.println("  2. Cash");
        System.out.println("  3. Loyalty points (10 points = $1.00)");
        int choice = input.readInt("Choose: ", 1, 3);

        if (choice == 1) {
            System.out.println("This is a simulation, so use any made-up number, for example 4111 1111 1111 1111.");
            String number = input.readLine("Card number (12 to 19 digits): ");
            while (!CardPayment.isValidNumber(number)) {
                System.out.println("The card number must have 12 to 19 digits, for example 4111 1111 1111 1111.");
                number = input.readLine("Card number (12 to 19 digits): ");
            }
            String holder = input.readLine("Cardholder name: ");
            while (holder.isEmpty()) {
                System.out.println("The cardholder name must not be empty.");
                holder = input.readLine("Cardholder name: ");
            }
            double balance = input.readMoney("Money on the card (simulation): $");
            return new CardPayment(number, holder, balance);
        }
        if (choice == 2) {
            double cash = input.readMoney("Cash handed over: $");
            return new CashPayment(cash);
        }
        int points = input.readInt("Loyalty points you have: ", 0, 1000000);
        return new LoyaltyPointsPayment(points);
    }
}
