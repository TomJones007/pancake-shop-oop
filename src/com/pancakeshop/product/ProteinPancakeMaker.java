package com.pancakeshop.product;

public class ProteinPancakeMaker extends PancakeMaker {

    @Override
    public Pancake createPancake() {
        return new ProteinPancake("Protein", 7.50, 3, 25);
    }
}
