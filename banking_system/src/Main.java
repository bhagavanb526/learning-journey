import model.*;
import service.BankService;

public class Main {

    public static void main(String[] args) {

        // Create Accounts
        SavingsAccount savings =
                new SavingsAccount(
                        101,
                        "John Doe",
                        5000,
                        1000
                );

        CheckingAccount checking =
                new CheckingAccount(
                        102,
                        "John Doe",
                        3000,
                        2000
                );

        // Create Customer
        Customer customer =
                new Customer(1, "John Doe");

        customer.addAccount(savings);
        customer.addAccount(checking);

        // Display Accounts
        customer.displayCustomerAccounts();

        // Transactions
        System.out.println("\n--- Transactions ---");

        BankService.performDeposit(savings, 1000);

        BankService.performWithdrawal(savings, 2000);

        BankService.performTransfer(savings, checking, 500);

        // Display Updated Accounts
        System.out.println("\n--- Updated Account Details ---");

        customer.displayCustomerAccounts();
    }
}