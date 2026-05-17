package model;

public class SavingsAccount extends Account {

    private double minimumBalance;

    public SavingsAccount(int accountNumber,
                          String accountHolder,
                          double balance,
                          double minimumBalance) {

        super(accountNumber, accountHolder, balance);
        this.minimumBalance = minimumBalance;
    }

    @Override
    public void withdraw(double amount) {

        if(amount <= 0) {
            System.out.println("Invalid amount");
            return;
        }

        if(balance - amount >= minimumBalance) {

            balance -= amount;
            System.out.println("Withdrawal successful");
        }
        else {
            System.out.println("Minimum balance requirement violated");
        }
    }
}