package transaction;

public class Accounts {
    // Member variables
    private String accnum;
    private double balance;

    // Constructor to initialize account details
    public Accounts(String accnum, double initialBalance) {
        this.accnum = accnum;
        this.balance = initialBalance;
    }

    // Method to deposit money
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Successfully deposited: ₹" + amount);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    // Method to withdraw money
    public void withdrawal(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Successfully withdrew: ₹" + amount);
        } else if (amount > balance) {
            System.out.println("Transaction failed: Insufficient balance.");
        } else {
            System.out.println("Invalid withdrawal amount.");
        }
    }

    // Getter methods to share details with the reports package
    public String getAccnum() {
        return accnum;
    }

    public double getBalance() {
        return balance;
    }
}


package reports;

// Importing the Accounts class from the transaction package to read its details
import transaction.Accounts;

public class TransactionReport {
    
    // Method to generate and print transaction/account details
    public void generateDetails(Accounts account) {
        System.out.println("\n======= TRANSACTION DETAILS =======");
        System.out.println("Account Number : " + account.getAccnum());
        System.out.println("Current Balance: ₹" + account.getBalance());
        System.out.println("===================================\n");
    }
}


import transaction.Accounts;
import reports.TransactionReport;

public class Main {
    public static void main(String[] args) {
        // 1. Create a new bank account with an initial balance
        Accounts myAccount = new Accounts("SBI987654321", 5000.0);
        
        // 2. Create a report generation object
        TransactionReport report = new TransactionReport();

        // Display initial statement
        System.out.println("--- Initial State ---");
        report.generateDetails(myAccount);

        // 3. Perform a deposit operation
        myAccount.deposit(2500.0);
        report.generateDetails(myAccount);

        // 4. Perform a withdrawal operation
        myAccount.withdrawal(1200.0);
        report.generateDetails(myAccount);
        
        // 5. Attempt an invalid withdrawal
        myAccount.withdrawal(7000.0);
        
        
        System.out.println("\nBharath u \n1WN25CS051");
    }
}

