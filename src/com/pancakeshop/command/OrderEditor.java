package com.pancakeshop.command;

import com.pancakeshop.notification.Notifier;
import com.pancakeshop.order.Order;
import com.pancakeshop.product.PancakeComponent;
import com.pancakeshop.topping.SyrupDecorator;
import com.pancakeshop.topping.ToppingDecorator;
import com.pancakeshop.topping.ToppingMenu;
import com.pancakeshop.util.Money;

import java.util.ArrayDeque;
import java.util.Deque;


public class OrderEditor {

    private Order order;
    private Notifier notifier;
    private Deque<Command> history = new ArrayDeque<>();

    public OrderEditor(Order order, Notifier notifier) {
        this.order = order;
        this.notifier = notifier;
    }

    
    public String addTopping(int number) {
        ToppingDecorator topping = ToppingMenu.create(number, order.getItem());
        String problem = findProblem(topping);
        if (problem != null) {
            return problem;
        }
        Command command = new AddToppingCommand(order, topping);
        command.execute();
        history.push(command);
        notifier.send("Added " + command.getDescription() + ". Price now: " + Money.format(order.getTotal()));
        return null;
    }

    public boolean canAdd(int number) {
        ToppingDecorator topping = ToppingMenu.create(number, order.getItem());
        return findProblem(topping) == null;
    }

    public boolean canUndo() {
        return !history.isEmpty();
    }

    public String getLastDescription() {
        if (history.isEmpty()) {
            return "nothing to undo";
        }
        return history.peek().getDescription();
    }

    public void undo() {
        if (history.isEmpty()) {
            System.out.println("Nothing to undo yet.");
            return;
        }
        Command command = history.pop();
        command.undo();
        notifier.send("Removed " + command.getDescription() + ". Price now: " + Money.format(order.getTotal()));
    }

   
    private String findProblem(ToppingDecorator newTopping) {
        PancakeComponent item = newTopping.getDecorated();
        while (item instanceof ToppingDecorator) {
            ToppingDecorator existing = (ToppingDecorator) item;
            if (newTopping instanceof SyrupDecorator && existing instanceof SyrupDecorator) {
                return "You already have " + existing.getToppingName() + ". Only one syrup or sauce is allowed.";
            }
            if (existing.getClass() == newTopping.getClass()) {
                return "You already added " + newTopping.getToppingName() + ".";
            }
            item = existing.getDecorated();
        }
        return null;
    }
}
