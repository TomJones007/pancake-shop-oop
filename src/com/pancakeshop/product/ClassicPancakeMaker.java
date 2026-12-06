package com.pancakeshop.product;

public class ClassicPancakeMaker extends PancakeMaker {

    @Override
    public Pancake createPancake() {
        return new ClassicPancake("Classic", 5.50, 4, true);
    }
}
