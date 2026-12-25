import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class InsufficientFundsException extends Exception {
    public InsufficientFundsException(String message) {
        super(message);
    }
}

class BankAccount {
    private double balance;
    private List<String> transactions;

    public BankAccount(double initialBalance) {
        this.balance = initialBalance;
        this.transactions = new ArrayList<>();
        transactions.add("Account opened with " + initialBalance);
    }

    public void deposit(double amount) {
        balance += amount;
        transactions.add("Deposited " + amount + " | Balance: " + balance);
        System.out.println("Money deposited successfully!");
    }

    public void withdraw(double amount) throws InsufficientFundsException {
        if (amount > balance) {
            throw new InsufficientFundsException("Insufficient Balance!");
        }
        balance -= amount;
        transactions.add("Withdrew " + amount + " | Balance: " + balance);
        System.out.println("Money withdrawn successfully!");
    }

    public double getBalance() {
        return balance;
    }

    public void printTransactions() {
        System.out.println("\n--- Transactions ---");
        for (String t : transactions) {
            System.out.println(t);
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BankAccount acc = new BankAccount(1000);

        while (true) {
            System.out.println("\n1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Print Transactions");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            if (choice == 1) {
                System.out.print("Enter amount: ");
                double amount = sc.nextDouble();
                acc.deposit(amount);
            } else if (choice == 2) {
                System.out.print("Enter amount: ");
                double amount = sc.nextDouble();
                try {
                    acc.withdraw(amount);
                } catch (InsufficientFundsException e) {
                    System.out.println(e.getMessage());
                }
            } else if (choice == 3) {
                System.out.println("Balance: " + acc.getBalance());
            } else if (choice == 4) {
                acc.printTransactions();
            } else if (choice == 5) {
                break;
            } else {
                System.out.println("Invalid choice!");
            }
        }
        sc.close();
    }
}
