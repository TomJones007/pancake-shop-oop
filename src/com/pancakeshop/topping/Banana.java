package com.pancakeshop.topping;

import com.pancakeshop.product.PancakeComponent;

public class Banana extends ToppingDecorator {

    public Banana(PancakeComponent decorated) {
        super(decorated);
    }

    @Override
    public String getToppingName() {
        return "banana";
    }

    @Override
    public double getToppingPrice() {
        return 1.00;
    }
}
