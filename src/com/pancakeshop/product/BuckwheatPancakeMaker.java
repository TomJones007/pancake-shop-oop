package com.pancakeshop.product;

public class BuckwheatPancakeMaker extends PancakeMaker {

    @Override
    public Pancake createPancake() {
        return new BuckwheatPancake("Buckwheat", 6.50, 4, true);
    }
}
