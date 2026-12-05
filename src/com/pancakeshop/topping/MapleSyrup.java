package com.pancakeshop.topping;

import com.pancakeshop.product.PancakeComponent;

public class MapleSyrup extends SyrupDecorator {

    public MapleSyrup(PancakeComponent decorated) {
        super(decorated);
    }

    @Override
    public String getToppingName() {
        return "maple syrup";
    }

    @Override
    public double getToppingPrice() {
        return 0.80;
    }
}
