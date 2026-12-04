package com.pancakeshop.payment;

import com.pancakeshop.util.Money;

public class CardPayment implements Payable {

    private String cardNumber;
    private String holderName;
    private double balance;

    public CardPayment(String cardNumber, String holderName, double balance) {
        this.cardNumber = cardNumber.replace(" ", "");
        this.holderName = holderName;
        this.balance = balance;
    }

    public static boolean isValidNumber(String number) {
        String digits = number.replace(" ", "");
        if (digits.length() < 12 || digits.length() > 19) {
            return false;
        }
        for (int i = 0; i < digits.length(); i++) {
            if (!Character.isDigit(digits.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public String getMaskedNumber() {
        return "**** " + cardNumber.substring(cardNumber.length() - 4);
    }

    @Override
    public boolean processPayment(double amount) {
        if (amount > balance) {
            System.out.println("Card declined: not enough money on the card (" + Money.format(balance) + ").");
            return false;
        }
        balance = Money.round(balance - amount);
        System.out.println("Paid " + Money.format(amount) + " by card " + getMaskedNumber()
                + " (" + holderName + "). Balance left: " + Money.format(balance));
        return true;
    }
}
