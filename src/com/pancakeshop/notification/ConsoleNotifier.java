package com.pancakeshop.notification;

public class ConsoleNotifier implements Notifier {

    @Override
    public void send(String message) {
        System.out.println("[Notification] " + message);
    }
}
