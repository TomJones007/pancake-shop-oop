package com.pancakeshop.topping;

import com.pancakeshop.product.PancakeComponent;

public class Honey extends SyrupDecorator {

    public Honey(PancakeComponent decorated) {
        super(decorated);
    }

    @Override
    public String getToppingName() {
        return "honey";
    }

    @Override
    public double getToppingPrice() {
        return 0.70;
    }
}
