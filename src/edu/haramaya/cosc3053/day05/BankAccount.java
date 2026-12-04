
package edu.haramaya.cosc3053.day05;

public class BankAccount {

    // TODO 5.1: Declare private fields

    private final String accountNumber;
    private String accountHolder;
    private double balance;

    private static final double MINIMUM_BALANCE = 25.00;


    // TODO 5.2: Constructor with validation

    public BankAccount(String accountNumber, String accountHolder,
                       double initialDeposit) {

        if (accountNumber == null || accountNumber.isBlank()) {
            throw new IllegalArgumentException("Invalid account number");
        }

        if (initialDeposit < MINIMUM_BALANCE) {
            throw new IllegalArgumentException(
                "Initial deposit must be at least $25.00"
            );
        }

        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = initialDeposit;
    }


    // Getter for account number

    public String getAccountNumber() {
        return accountNumber;
    }


    // Getter for account holder

    public String getAccountHolder() {
        return accountHolder;
    }


    // Getter for balance

    public double getBalance() {
        return balance;
    }


    // TODO 5.3: Deposit money

    public boolean deposit(double amount) {

        if (amount <= 0.0) {
            return false;
        }

        balance += amount;

        System.out.printf(
            "[SUCCESS] Deposited $%.2f -> New Balance: $%.2f%n",
            amount, balance
        );

        return true;
    }


    // TODO 5.4: Withdraw money

    public boolean withdraw(double amount) {

        if (amount <= 0.0) {
            return false;
        }

        if (balance - amount < MINIMUM_BALANCE) {

            System.out.printf(
                "[REJECTED] Withdrawal of $%.2f denied: "
                + "Remaining balance ($%.2f) would fall below "
                + "$%.2f minimum balance requirement.%n",
                amount, balance - amount, MINIMUM_BALANCE
            );

            return false;
        }

        balance -= amount;

        System.out.printf(
            "[SUCCESS] Withdrew $%.2f -> New Balance: $%.2f%n",
            amount, balance
        );

        return true;
    }


    // Main method: Test our BankAccount class

    public static void main(String[] args) {

        BankAccount acc = new BankAccount(
            "ACC-101", "Abebe Bekele", 500.00
        );

        acc.deposit(150.00);

        acc.withdraw(100.00);

        acc.withdraw(600.00);
    }
}

