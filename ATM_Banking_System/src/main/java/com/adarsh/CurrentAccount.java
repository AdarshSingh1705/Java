package com.adarsh;

public class CurrentAccount extends Account{
    private static final double OVERDRAFT_LIMIT = 10_000;

    public CurrentAccount(long accountNumber, String accountHolderName, double balance, int pin){
        super(accountNumber, accountHolderName, balance, pin);
    }

    @Override
    public void withdraw(double amount) throws InsufficientBalanceException{
        validateAmount(amount);
        if(amount > checkBalance() + OVERDRAFT_LIMIT){
            throw new InsufficientBalanceException("Insufficient Balance. ");
        }
        debit(amount);
    }

}
