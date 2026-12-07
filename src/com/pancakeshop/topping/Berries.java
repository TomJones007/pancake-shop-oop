package com.pancakeshop.topping;

import com.pancakeshop.product.PancakeComponent;

public class Berries extends ToppingDecorator {

    public Berries(PancakeComponent decorated) {
        super(decorated);
    }

    @Override
    public String getToppingName() {
        return "berries";
    }

    @Override
    public double getToppingPrice() {
        return 1.50;
    }
}
