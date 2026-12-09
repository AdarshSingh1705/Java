package com.adarsh;

import java.util.NoSuchElementException;
import java.util.Scanner;

public class Main {
    private static final Scanner in = new Scanner(System.in);

    public static void main(String[] args) {
        ATM atm = new ATM(101, "Greater Noida");

        Customer rahul = new Customer(1, "Rahul", "9000000001");
        rahul.addAccount(new SavingsAccount(1001, "Rahul", 20_000, 1234));
        Customer priya = new Customer(2, "Priya", "9000000002");
        priya.addAccount(new CurrentAccount(1002, "Priya", 15_000, 4321));
        rahul.getAccounts().forEach(atm::registerAccount);
        priya.getAccounts().forEach(atm::registerAccount);

        try {
            while (true) {
                System.out.println("\n===== ATM =====  (account number 0 to exit)");
                try {
                    long number = Long.parseLong(prompt("Account Number: "));
                    if (number == 0) break;
                    atm.authenticateUser(number, Integer.parseInt(prompt("PIN: ")));
                    System.out.println("Authentication Successful.");
                    session(atm);
                } catch (NumberFormatException e) {
                    System.out.println("Error: Please enter numbers only.");
                } catch (AuthenticationException e) {
                    System.out.println("Error: " + e.getMessage());
                }
            }
        } catch (NoSuchElementException e) {
            System.out.println("\nInput closed.");
        }
        System.out.println("Thank you!");
    }

    private static void session(ATM atm) {
        while (true) {
            System.out.println("\n1.Balance  2.Deposit  3.Withdraw  4.Mini Statement  5.Change PIN  6.Logout");
            try {
                switch (prompt("Choice: ")) {
                    case "1":
                        System.out.printf("Balance: Rs. %.2f%n", atm.checkBalance());
                        break;
                    case "2":
                        atm.depositCash(Double.parseDouble(prompt("Amount: ")));
                        System.out.printf("Deposited. Balance: Rs. %.2f%n", atm.checkBalance());
                        break;
                    case "3":
                        atm.withdrawCash(Double.parseDouble(prompt("Amount: ")));
                        System.out.printf("Collect cash. Balance: Rs. %.2f%n", atm.checkBalance());
                        break;
                    case "4":
                        atm.generateMiniStatement();
                        break;
                    case "5":
                        int oldPin = Integer.parseInt(prompt("Old PIN: "));
                        int newPin = Integer.parseInt(prompt("New PIN: "));
                        atm.changePin(oldPin, newPin);
                        System.out.println("PIN changed successfully.");
                        break;
                    case "6":
                        atm.logout();
                        return;
                    default:
                        System.out.println("Invalid choice.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter a valid number.");
            } catch (AuthenticationException | InsufficientBalanceException
                     | IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static String prompt(String label) {
        System.out.print(label);
        return in.nextLine().trim();
    }
}