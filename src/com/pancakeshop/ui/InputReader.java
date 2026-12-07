package com.pancakeshop.ui;

import java.util.Scanner;

public class InputReader {

    private Scanner scanner;

    public InputReader(Scanner scanner) {
        this.scanner = scanner;
    }

    public String readLine(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    public int readInt(String prompt, int min, int max) {
        while (true) {
            String line = readLine(prompt);
            try {
                int number = Integer.parseInt(line);
                if (number >= min && number <= max) {
                    return number;
                }
                System.out.println("Please enter a number from " + min + " to " + max + ".");
            } catch (NumberFormatException e) {
                System.out.println("\"" + line + "\" is not a whole number. Please enter a number from "
                        + min + " to " + max + ".");
            }
        }
    }

    public double readMoney(String prompt) {
        while (true) {
            String line = readLine(prompt).replace(',', '.');
            try {
                double amount = Double.parseDouble(line);
                // parseDouble accepts "NaN" and "Infinity", we do not want them
                if (Double.isNaN(amount) || Double.isInfinite(amount) || amount < 0) {
                    System.out.println("Please enter an amount like 12.50.");
                } else {
                    return amount;
                }
            } catch (NumberFormatException e) {
                System.out.println("\"" + line + "\" is not a valid amount. Example: 12.50");
            }
        }
    }

    public boolean readYesNo(String prompt) {
        while (true) {
            String answer = readLine(prompt).toLowerCase();
            if (answer.equals("y") || answer.equals("yes")) {
                return true;
            }
            if (answer.equals("n") || answer.equals("no")) {
                return false;
            }
            System.out.println("Please answer y or n.");
        }
    }
}
