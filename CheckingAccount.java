public class CheckingAccount extends Account {

    public CheckingAccount() {
        super();
    }

    public CheckingAccount(double balance) {
        super(balance);
    }

    @Override
    public void withdraw(double amount) throws InsufficientFundsException {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount.");
            return;
        }
        if (amount <= balance) {
            balance -= amount;
            addTransaction(TransactionType.WITHDRAWAL, amount, "Withdrawal from Checking");
            System.out.println("Successfully withdrew from Checking: $" + amount);
        } else {
            throw new InsufficientFundsException("Insufficient balance in Checking Account. Available: $" + balance);
        }
    }

    @Override
    public String toString() {
        return "Checking Account [Balance: $" + String.format("%.2f", balance) + "]";
    }
}
