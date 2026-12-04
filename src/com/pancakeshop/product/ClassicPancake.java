package com.pancakeshop.product;

public class ClassicPancake extends Pancake {

    private boolean usesButtermilk;

    public ClassicPancake(String name, double basePrice, int pieces, boolean usesButtermilk) {
        super(name, basePrice, pieces);
        this.usesButtermilk = usesButtermilk;
    }

    public boolean isUsesButtermilk() {
        return usesButtermilk;
    }

    public void setUsesButtermilk(boolean usesButtermilk) {
        this.usesButtermilk = usesButtermilk;
    }

    @Override
    public String getBatterStyle() {
        if (usesButtermilk) {
            return "buttermilk batter";
        }
        return "milk batter";
    }
}
