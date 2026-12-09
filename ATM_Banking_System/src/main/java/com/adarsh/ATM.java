package com.adarsh;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ATM {
    private final static int MAX_ATTEMPTS = 3;

    private int atmId;
    private String  location;
    private final List<Transaction> transactions = new ArrayList<>();
    private final Map<Long, Account> accounts = new HashMap<>();
    private final Map<Long, Integer> failedAttempts = new HashMap<>();
    private Account currentAccount; // null = nobody logged in

    public ATM(int atmId, String location){
        this.atmId = atmId;
        this.location = location;
    }

    public void registerAccount(Account account) {
        if (accounts.putIfAbsent(account.getAccountNumber(), account) != null) {
            throw new IllegalArgumentException("Account number already exists.");
        }
    }

    public void authenticateUser(long accountNumber, int pin) throws AuthenticationException {
        currentAccount = null;
        Account account = accounts.get(accountNumber);
        if(account == null){
            throw new AuthenticationException("Invalid Account number or PIN. ");
        }
        int attempts = failedAttempts.getOrDefault(accountNumber, 0);

        if(attempts >= MAX_ATTEMPTS){
            throw new AuthenticationException(" Account locked contact you bacnk. ");
        }
        if(!account.verifyPin(pin)){
            failedAttempts.put(accountNumber, attempts + 1);
            throw new AuthenticationException(attempts + 1>= MAX_ATTEMPTS
                        ? "Account locked contact your bank. "
                        : "Invalid Account number of Pin. ");
        }
        failedAttempts.remove(accountNumber);
        currentAccount = account;
    }

    public void withdrawCash(double amount) throws AuthenticationException, InsufficientBalanceException{

        Account account = requireLogin();
        account.withdraw(amount);
        record(account,  "Withdrawal", amount);
    }

    public void depositCash(double amount)  throws AuthenticationException{
        Account account = requireLogin();
        account.deposit(amount);
        record(account, "Deposit", amount);
    }

    public double checkBalance() throws AuthenticationException{
        return requireLogin().checkBalance();
    }

    public void generateMiniStatement() throws AuthenticationException{
        long  number = requireLogin().getAccountNumber();
        System.out.println("--- Statement | ATM " + atmId + ", " + location + " ---");
        boolean found = false;
        for(Transaction t : transactions){
            if(t.getAccountNumber() == number){
                t.displayTransaction();
                found = true;
            }
        }
        if(!found){
            System.out.println("No Transaction has been done yet! ");
        }
    }

    public void changePin(int oldPin, int newPin) throws AuthenticationException{
        requireLogin().changePin(oldPin, newPin);
    }

    public void logout(){
        currentAccount = null;
    }

    private Account requireLogin() throws AuthenticationException {
        if(currentAccount == null){
            throw  new AuthenticationException("Please log in first!");
        }
        return currentAccount;
    }

    private void record(Account account, String type, double amount){
        transactions.add(new Transaction(account.getAccountNumber(), type, amount, account.checkBalance()));
    }

}
