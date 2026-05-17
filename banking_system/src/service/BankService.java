package service;

import model.Account;

public class BankService {

    public static void performDeposit(Account account, double amount) {

        account.deposit(amount);
    }

    public static void performWithdrawal(Account account, double amount) {

        account.withdraw(amount);
    }

    public static void performTransfer(Account from,
                                       Account to,
                                       double amount) {

        from.transfer(to, amount);
    }
}