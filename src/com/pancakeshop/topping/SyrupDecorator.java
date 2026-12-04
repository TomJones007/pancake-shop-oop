package com.pancakeshop.topping;

import com.pancakeshop.product.PancakeComponent;

public abstract class SyrupDecorator extends ToppingDecorator {

    public SyrupDecorator(PancakeComponent decorated) {
        super(decorated);
    }
}
