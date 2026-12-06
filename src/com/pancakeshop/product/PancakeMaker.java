package com.pancakeshop.product;

import com.pancakeshop.util.Money;

public abstract class PancakeMaker {

    public abstract Pancake createPancake();

    public String getMenuLine() {
        Pancake pancake = createPancake();
        return pancake.getDescription() + " - " + Money.format(pancake.getPrice());
    }
}
