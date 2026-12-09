package com.adarsh;

public class SavingsAccount extends Account{

    public SavingsAccount(long accountNumber, String accountHolderName, double balance, int pin){
        super(accountNumber, accountHolderName, balance, pin);
    }

    @Override
    public void withdraw(double amount) throws InsufficientBalanceException {
        validateAmount(amount);
        if(amount > checkBalance()){
            throw new InsufficientBalanceException("Insufficient Balance. ");
        }
        debit(amount);
    }

}
