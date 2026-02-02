import java.util.ArrayList;
import java.util.List;

public abstract class Account {
    protected double balance;
    protected List<Transaction> transactionHistory;

    public Account() {
        this.balance = 0.0;
        this.transactionHistory = new ArrayList<>();
    }

    public Account(double balance) {
        this.balance = balance;
        this.transactionHistory = new ArrayList<>();
        addTransaction(TransactionType.DEPOSIT, balance, "Initial deposit");
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            addTransaction(TransactionType.DEPOSIT, amount, "Deposit to account");
            System.out.println("Successfully deposited: $" + amount);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    public void addTransaction(TransactionType type, double amount, String description) {
        transactionHistory.add(new Transaction(type, amount, description));
    }

    public abstract void withdraw(double amount) throws InsufficientFundsException;

    public void printStatement() {
        System.out.println("\n--- Transaction History ---");
        if (transactionHistory.isEmpty()) {
            System.out.println("No transactions found.");
        } else {
            for (Transaction t : transactionHistory) {
                System.out.println(t);
            }
        }
        System.out.printf("Current Balance: $%.2f\n", balance);
    }
}
