package com.adarsh;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Customer {

    private final int customerId;
    private final String customerName;
    private final String mobileNumber;
    private final List<Account> accounts = new ArrayList<>();

    public Customer(int customerId, String customerName, String mobileNumber){
        this.customerId  = customerId;
        this.customerName = customerName;
        this.mobileNumber = mobileNumber;

    }

    public void viewProfile() {
        System.out.println("Customer ID: " + customerId + " | Name: " + customerName
                + " | Mobile: " + mobileNumber);
    }

    public void addAccount(Account account){
        accounts.add(account);
    }

    public void viewAccount(){
        accounts.forEach(a -> System.out.println(a.displayAccountDetails()));
    }

    public List<Account> getAccounts(){
        return Collections.unmodifiableList(accounts);
    }

}
