package com.pancakeshop.topping;

import com.pancakeshop.product.PancakeComponent;

public class WhippedCream extends ToppingDecorator {

    public WhippedCream(PancakeComponent decorated) {
        super(decorated);
    }

    @Override
    public String getToppingName() {
        return "whipped cream";
    }

    @Override
    public double getToppingPrice() {
        return 0.90;
    }
}
