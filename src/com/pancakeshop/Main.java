package com.pancakeshop;

import com.pancakeshop.notification.ConsoleNotifier;
import com.pancakeshop.notification.Notifier;
import com.pancakeshop.notification.SmsNotifier;
import com.pancakeshop.product.BuckwheatPancakeMaker;
import com.pancakeshop.product.ClassicPancakeMaker;
import com.pancakeshop.product.PancakeMaker;
import com.pancakeshop.product.ProteinPancakeMaker;
import com.pancakeshop.ui.InputReader;
import com.pancakeshop.ui.PancakeShopApp;

import java.util.ArrayList;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        InputReader input = new InputReader(new Scanner(System.in));
        try {
            Notifier notifier = chooseNotifier(input);

            ArrayList<PancakeMaker> makers = new ArrayList<>();
            makers.add(new ClassicPancakeMaker());
            makers.add(new BuckwheatPancakeMaker());
            makers.add(new ProteinPancakeMaker());

            PancakeShopApp app = new PancakeShopApp(input, notifier, makers);
            app.run();
        } catch (NoSuchElementException e) {
            System.out.println();
            System.out.println("Input closed. Goodbye!");
        }
    }

    private static Notifier chooseNotifier(InputReader input) {
        System.out.println("How should we notify you about your order?");
        System.out.println("  1. On the screen");
        System.out.println("  2. By SMS");
        int choice = input.readInt("Choose: ", 1, 2);
        if (choice == 1) {
            return new ConsoleNotifier();
        }
        String phone = input.readLine("Phone number: ");
        while (!isPhoneNumber(phone)) {
            System.out.println("The phone number must have 7 to 15 digits, for example +998901234567.");
            phone = input.readLine("Phone number: ");
        }
        return new SmsNotifier(phone);
    }

    private static boolean isPhoneNumber(String phone) {
        String text = phone.replace(" ", "");
        if (text.startsWith("+")) {
            text = text.substring(1);
        }
        if (text.length() < 7 || text.length() > 15) {
            return false;
        }
        for (int i = 0; i < text.length(); i++) {
            if (!Character.isDigit(text.charAt(i))) {
                return false;
            }
        }
        return true;
    }
}