package model;

public class CheckingAccount extends Account {

    private double overdraftLimit;

    public CheckingAccount(int accountNumber,
                           String accountHolder,
                           double balance,
                           double overdraftLimit) {

        super(accountNumber, accountHolder, balance);
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public void withdraw(double amount) {

        if(amount <= 0) {
            System.out.println("Invalid amount");
            return;
        }

        if(balance + overdraftLimit >= amount) {

            balance -= amount;
            System.out.println("Withdrawal successful");
        }
        else {
            System.out.println("Overdraft limit exceeded");
        }
    }
}