package com.pancakeshop.topping;

import com.pancakeshop.product.PancakeComponent;

public class ChocolateSauce extends SyrupDecorator {

    public ChocolateSauce(PancakeComponent decorated) {
        super(decorated);
    }

    @Override
    public String getToppingName() {
        return "chocolate sauce";
    }

    @Override
    public double getToppingPrice() {
        return 1.00;
    }
}
