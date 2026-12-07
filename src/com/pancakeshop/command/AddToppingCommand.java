package com.pancakeshop.command;

import com.pancakeshop.order.Order;
import com.pancakeshop.topping.ToppingDecorator;


public class AddToppingCommand implements Command {

    private Order order;
    private ToppingDecorator topping;

    public AddToppingCommand(Order order, ToppingDecorator topping) {
        this.order = order;
        this.topping = topping;
    }

    @Override
    public void execute() {
        order.setItem(topping);
    }

    @Override
    public void undo() {
        order.setItem(topping.getDecorated());
    }

    @Override
    public String getDescription() {
        return topping.getToppingName();
    }
}
