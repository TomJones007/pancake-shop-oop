package com.pancakeshop.payment;

import com.pancakeshop.util.Money;

public class LoyaltyPointsPayment implements Payable {

    private int points;

    public LoyaltyPointsPayment(int points) {
        this.points = points;
    }

    public int getPoints() {
        return points;
    }

    @Override
    public boolean processPayment(double amount) {
        int cents = (int) Math.round(amount * 100);
        int needed = (cents + 9) / 10; 
        if (needed > points) {
            System.out.println("Not enough points: you have " + points + ", you need " + needed + ".");
            return false;
        }
        points = points - needed;
        System.out.println("Paid " + Money.format(amount) + " with " + needed
                + " loyalty points. Points left: " + points);
        return true;
    }
}
