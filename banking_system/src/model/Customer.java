package model;

import java.util.ArrayList;
import java.util.List;

public class Customer {

    private int customerId;
    private String customerName;

    // Customer HAS-A multiple accounts
    private List<Account> accounts;

    public Customer(int customerId, String customerName) {

        this.customerId = customerId;
        this.customerName = customerName;
        this.accounts = new ArrayList<>();
    }

    public void addAccount(Account account) {

        accounts.add(account);
    }

    public void displayCustomerAccounts() {

        System.out.println("\nCustomer: " + customerName);

        for(Account account : accounts) {

            account.displayAccountInfo();
        }
    }

    public List<Account> getAccounts() {
        return accounts;
    }
}