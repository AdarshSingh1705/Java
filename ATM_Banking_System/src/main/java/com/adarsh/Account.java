package com.adarsh;

public abstract class Account {

    private final long accountNumber;
    private final String accountHolderName;
    private double balance;
    private int pin;

    protected Account(long accountNumber, String accountHolderName, double balance, int pin){
        if(!Double.isFinite(balance) || balance < 0){
            throw new IllegalArgumentException("Opening Balance cannot be negative");
        }
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
        this.pin = pin;
    }

    public abstract void withdraw(double amount) throws InsufficientBalanceException;

    public void deposit(double amount) {

            validateAmount(amount);
            balance = balance + amount;
//            System.out.println("Your account has been credited with INR of " + amount +
//                    "Your total available balance is " + balance);
    }

    public double checkBalance(){
        return balance;
    }

    public String displayAccountDetails(){
        return String.format("%s | A/C: %d | Holder: %s | Balance: Rs. %.2f",
                getClass().getSimpleName(), accountNumber, accountHolderName, balance);
    }

    protected void debit(double amount){
        balance = balance - amount;
    }

    public long getAccountNumber(){
        return accountNumber;
    }

    public boolean verifyPin(int pin){
        if(this.pin == pin){
            return  true;
        }
        return false;
    }

    protected static void validateAmount(double amount) {
        if (!Double.isFinite(amount) || amount <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero.");
        }
    }


    public void changePin(int oldPin, int newPin) throws AuthenticationException {
        if (!verifyPin(oldPin)) {
            throw new AuthenticationException("Old PIN is incorrect.");
        }
        validatePinFormat(newPin);
        if (oldPin == newPin) {
            throw new IllegalArgumentException("New PIN must be different from old PIN.");
        }
        pin = newPin;
    }

    private static void validatePinFormat(int pin) {
        if (pin < 1000 || pin > 9999) {
            throw new IllegalArgumentException("PIN must be 4 digits (1000-9999).");
        }
    }

}
