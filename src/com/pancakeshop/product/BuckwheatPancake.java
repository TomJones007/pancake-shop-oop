package com.pancakeshop.product;

public class BuckwheatPancake extends Pancake {

    private boolean glutenFree;

    public BuckwheatPancake(String name, double basePrice, int pieces, boolean glutenFree) {
        super(name, basePrice, pieces);
        this.glutenFree = glutenFree;
    }

    public boolean isGlutenFree() {
        return glutenFree;
    }

    public void setGlutenFree(boolean glutenFree) {
        this.glutenFree = glutenFree;
    }

    @Override
    public String getBatterStyle() {
        if (glutenFree) {
            return "gluten-free buckwheat batter";
        }
        return "buckwheat batter";
    }
}
