package model;

public abstract class Account implements Transaction {

    private int accountNumber;
    private String accountHolder;
    protected double balance;

    // Constructor
    public Account(int accountNumber, String accountHolder, double balance) {

        if(balance < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative");
        }

        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    // Encapsulation (Getters)
    public int getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public double getBalance() {
        return balance;
    }

    // Deposit
    @Override
    public void deposit(double amount) {

        if(amount <= 0) {
            System.out.println("Deposit amount must be positive");
            return;
        }

        balance += amount;

        System.out.println(amount + " deposited successfully");
    }

    // Withdraw (abstract -> polymorphism)
    @Override
    public abstract void withdraw(double amount);

    // Transfer
    @Override
    public void transfer(Account targetAccount, double amount) {

        if(targetAccount == null) {
            System.out.println("Invalid target account");
            return;
        }

        if(amount <= 0) {
            System.out.println("Transfer amount must be positive");
            return;
        }

        if(balance >= amount) {

            this.balance -= amount;
            targetAccount.balance += amount;

            System.out.println("Transfer successful");
        }
        else {
            System.out.println("Insufficient balance");
        }
    }

    // Display
    public void displayAccountInfo() {

        System.out.println("----------------------------");
        System.out.println("Account Number : " + accountNumber);
        System.out.println("Holder Name    : " + accountHolder);
        System.out.println("Balance        : " + balance);
    }
}