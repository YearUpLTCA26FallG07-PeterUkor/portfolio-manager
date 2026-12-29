package com.pluralsight;

import java.util.Scanner;

public class Main {
    public static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== Welcome to Portfolio Management System ===");
        System.out.println("Please create a portfolio");

        String owner = promptForText("Your name: ");
        String portfolioName = promptForText("Portfolio name: ");
        Portfolio portfolio = new Portfolio(portfolioName, owner);

        int numberOfAssets = promptForInt("How many assets do you want to enter? ");

        // create each asset and add it to the portfolio
        for (int i = 1; i <= numberOfAssets; i++) {
            System.out.println("\n--- Asset " + i + " of " + numberOfAssets + " ---");
            Valuable asset = createAsset();
            portfolio.add(asset);
        }

        System.out.println("\n=== " + portfolioName + " ===");
        System.out.println("Owner: " + owner);
        System.out.printf("Total value: $%.2f%n", portfolio.getValue());
    }

    // ask for the type of asset, then ask for the values that type needs
    public static Valuable createAsset() {
        System.out.println("1) Jewelry");
        System.out.println("2) Gold");
        System.out.println("3) House");
        System.out.println("4) Bank Account");
        System.out.println("5) Credit Card");

        while (true) {
            int choice = promptForInt("Type of asset: ");

            switch (choice) {
                case 1:
                    return createJewelry();
                case 2:
                    return createGold();
                case 3:
                    return createHouse();
                case 4:
                    return createBankAccount();
                case 5:
                    return createCreditCard();
                default:
                    System.out.println("Please enter a number from 1 to 5.");
            }
        }
    }

    public static Jewelry createJewelry() {
        String name = promptForText("Name: ");
        double karat = promptForDouble("Karat: ");
        return new Jewelry(name, karat);
    }

    public static Gold createGold() {
        String name = promptForText("Name: ");
        double weight = promptForDouble("Weight: ");
        return new Gold(name, weight);
    }

    public static House createHouse() {
        String name = promptForText("Name: ");
        int yearBuilt = promptForInt("Year built: ");
        int squareFeet = promptForInt("Square feet: ");
        int bedrooms = promptForInt("Bedrooms: ");
        return new House(name, yearBuilt, squareFeet, bedrooms);
    }

    public static BankAccount createBankAccount() {
        String name = promptForText("Name: ");
        String accountNumber = promptForText("Account number: ");
        double balance = promptForDouble("Balance: ");
        return new BankAccount(name, accountNumber, balance);
    }

    public static CreditCard createCreditCard() {
        String cardNumber = promptForText("Card number: ");
        String accountNumber = promptForText("Account number: ");
        double balance = promptForDouble("Balance owed: ");
        double creditLimit = promptForDouble("Credit limit: ");
        return new CreditCard(cardNumber, accountNumber, balance, creditLimit);
    }

    public static String promptForText(String message) {
        System.out.print(message);
        return input.nextLine().trim();
    }

    // keep asking until the user enters a whole number that is 0 or more
    public static int promptForInt(String message) {
        while (true) {
            try {
                int number = Integer.parseInt(promptForText(message));
                if (number >= 0) {
                    return number;
                }
            } catch (NumberFormatException e) {
                // fall through to the error message
            }
            System.out.println("Please enter a whole number, 0 or more.");
        }
    }

    // same as promptForInt but allows decimals
    public static double promptForDouble(String message) {
        while (true) {
            try {
                double number = Double.parseDouble(promptForText(message));
                if (number >= 0) {
                    return number;
                }
            } catch (NumberFormatException e) {
                // fall through to the error message
            }
            System.out.println("Please enter a number, 0 or more.");
        }
    }
}
