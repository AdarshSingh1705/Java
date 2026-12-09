package com.adarsh;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaction {

    private static int nextId = 1;

    private final int transactionId;
    private final long accountNumber; // needed to filter statements per account
    private final String transactionType;
    private final double amount;
    private final String transactionDate;
    private final double updatedBalance;

    public Transaction(long accountNumber, String type, double amount, double updatedBalance){
        this.transactionId = nextId++;
        this.accountNumber = accountNumber;
        this.transactionType = type;
        this.amount = amount;
        this.updatedBalance = updatedBalance;
        this.transactionDate = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss"));
    }

    public long getAccountNumber(){
        return accountNumber;
    }

    public void  displayTransaction(){
        System.out.printf("#%d | %s | %-10s | Rs. %.2f | Balance: Rs. %.2f%n",
                transactionId, transactionDate, transactionType, amount, updatedBalance);
    }

}
