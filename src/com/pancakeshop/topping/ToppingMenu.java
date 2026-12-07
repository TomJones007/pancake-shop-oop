package com.pancakeshop.topping;

import com.pancakeshop.product.PancakeComponent;

public class ToppingMenu {

    public static final int COUNT = 6;

    private ToppingMenu() {
    }

    public static ToppingDecorator create(int number, PancakeComponent item) {
        switch (number) {
            case 1:
                return new MapleSyrup(item);
            case 2:
                return new Honey(item);
            case 3:
                return new ChocolateSauce(item);
            case 4:
                return new Berries(item);
            case 5:
                return new Banana(item);
            case 6:
                return new WhippedCream(item);
            default:
                return null;
        }
    }
}
