package com.pancakeshop.payment;

import com.pancakeshop.util.Money;

public class CashPayment implements Payable {

    private double cash;

    public CashPayment(double cash) {
        this.cash = cash;
    }

    @Override
    public boolean processPayment(double amount) {
        if (cash < amount) {
            System.out.println("Not enough cash: " + Money.format(cash) + " given, "
                    + Money.format(amount) + " needed.");
            return false;
        }
        System.out.println("Paid " + Money.format(amount) + " in cash. Change: "
                + Money.format(Money.round(cash - amount)));
        return true;
    }
}
