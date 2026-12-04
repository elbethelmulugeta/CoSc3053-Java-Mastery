
package edu.haramaya.cosc3053.day06;

// Import the BankAccount class from Day 5
import edu.haramaya.cosc3053.day05.BankAccount;

public class BankAccountTransfer {

    // TODO 6.1: Transfer money between two accounts
    public static boolean transfer(
            BankAccount src, BankAccount dest, double amount) {

        // Check whether the accounts and amount are valid
        if (src == null || dest == null || src == dest || amount <= 0.0) {
            return false;
        }

        // First, withdraw money from the source account
        if (!src.withdraw(amount)) {
            return false;
        }

        // Next, deposit money into the destination account
        if (dest.deposit(amount)) {
            return true;
        }

        // If the deposit fails, return the money to the source
        src.deposit(amount);

        return false;
    }

    public static void main(String[] args) {

        // Create the first bank account
        BankAccount acc1 = new BankAccount("ACC-101", "Abebe", 500.0);

        // Create the second bank account
        BankAccount acc2 = new BankAccount("ACC-102", "Kebede", 200.0);

        // Transfer $150 from acc1 to acc2
        boolean success = transfer(acc1, acc2, 150.0);

        // Display the transfer result
        System.out.println("Transfer Success: " + success);

        // Display both account balances
        System.out.println("ACC-101 Balance: $" + acc1.getBalance());
        System.out.println("ACC-102 Balance: $" + acc2.getBalance());
    }
}

