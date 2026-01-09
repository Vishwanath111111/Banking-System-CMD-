package bankapp;

import java.io.Serializable;

/**
 * Represents operations available on a bank account (used by the ATM UI).
 * This class is serializable so account objects can be persisted to disk.
 */
public class ATMOperations implements Serializable {

    // Account holder name
    private String name;
    // Numeric account number (unique key)
    private int accNumber;
    // Account type (Saving/Current/Salary)
    private String accType;
    // Numeric PIN used for basic authentication
    private short PIN;
    // Current account balance
    private double balance;

    /**
     * Create a new account object. Balance starts at 0.0.
     * Parameters (in simple words):
     * name - owner's name
     * accType - type like Saving/Current/Salary
     * accNumber - numeric account id
     * PIN - numeric password for ATM actions
     */
    public ATMOperations(String name, String accType, int accNumber, short PIN) {
        this.name = name;
        this.accType = accType;
        this.accNumber = accNumber;
        this.PIN = PIN;
        this.balance = 0.0;
    }

    // --- PIN Verification ---
    /**
     * Check if the number the user typed equals the stored PIN.
     * Returns true when they match, false otherwise.
     */
    public boolean verifyPin(short PIN) {
        return this.PIN == PIN;
    }

    // --- Deposit ---
    /**
     * Add money to the account. This program requires at least 100 to deposit.
     * If amount is valid, add it to `balance` and show the new balance.
     */
    public void deposite(double amount) {
        if (amount >= 100) {
            balance += amount;
            System.out.println("Amount Deposited: " + amount);
            System.out.println("Updated Balance: " + balance);
        } else {
            // Tell the user about the minimum deposit rule
            System.out.println("Minimum deposit amount is Rs.100");
        }
    }

    // --- Withdraw ---
    /**
     * Remove money from the account. First check the PIN. Then check
     * that amount is at least 100 and there is enough money in account.
     * If checks pass, subtract amount and print new balance.
     */
    public void Withdraw(double amount, short pin) {
        if (!verifyPin(pin)) {
            System.out.println("Incorrect PIN!");
            return;
        }

        if (amount >= 100 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdraw Successful!");
            System.out.println("Remaining Balance: " + balance);
        } else {
            // Either user asked for too much or amount is invalid
            System.out.println("Insufficient balance OR invalid amount.");
        }
    }

    // --- Check Balance ---
    /**
     * Show how much money is in this account. User must give correct PIN.
     */
    public void CheckBalance(short pin) {
        if (verifyPin(pin)) {
            System.out.println("Current Balance: " + balance);
        } else {
            System.out.println("Incorrect PIN");
        }
    }

    // --- Change PIN ---
    /**
     * Change the PIN number. User must enter the old PIN first.
     */
    public void changePin(short oldPIN, short newPin) {
        if (verifyPin(oldPIN)) {
            this.PIN = newPin;
            System.out.println("PIN changed successfully!");
        } else {
            System.out.println("Incorrect Old PIN");
        }
    }

        // --- View Data ---
        /**
         * Print a small table with account number, owner name and balance.
         * This is just a quick, human-friendly view for console output.
         */
        public void viewData() {
        System.out.println("-------------------------------------------------------------");
        System.out.printf("| %-12s | %-15s | %-10s |\n",
            "Account No", "Holder Name", "Balance" , "Account Type");
        System.out.println("-------------------------------------------------------------");

        // Show the actual account values in the same order
        System.out.printf("| %-12d | %-15s | %-10.2f |\n",
            accNumber, name, balance , accType);

        System.out.println("-------------------------------------------------------------");
        }

}
