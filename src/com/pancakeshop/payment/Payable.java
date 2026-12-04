package com.pancakeshop.payment;

public interface Payable {

    boolean processPayment(double amount);
}
