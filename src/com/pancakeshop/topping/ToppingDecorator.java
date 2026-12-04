package com.pancakeshop.topping;

import com.pancakeshop.product.PancakeComponent;

public abstract class ToppingDecorator implements PancakeComponent {

    protected PancakeComponent decorated;

    public ToppingDecorator(PancakeComponent decorated) {
        this.decorated = decorated;
    }

    public PancakeComponent getDecorated() {
        return decorated;
    }

    public abstract String getToppingName();

    public abstract double getToppingPrice();

    @Override
    public String getDescription() {
        return decorated.getDescription() + " + " + getToppingName();
    }

    @Override
    public double getPrice() {
        return decorated.getPrice() + getToppingPrice();
    }
}
