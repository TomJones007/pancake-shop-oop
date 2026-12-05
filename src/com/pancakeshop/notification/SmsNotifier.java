package com.pancakeshop.notification;

public class SmsNotifier implements Notifier {

    private String phoneNumber;

    public SmsNotifier(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    @Override
    public void send(String message) {
        System.out.println("[SMS to " + phoneNumber + "] " + message);
    }
}
