public class SavingAccount extends Account {
    private double interestRate;
    private int accountId;

    public SavingAccount() {
        super();
        this.interestRate = 0.05; // Default interest rate
    }

    public SavingAccount(double balance) {
        super(balance);
        this.interestRate = 0.05;
    }

    public SavingAccount(double balance, double interestRate) {
        super(balance);
        this.interestRate = interestRate;
    }

    public void setAccountId(int accountId) {
        this.accountId = accountId;
    }

    public int getAccountId() {
        return accountId;
    }

    public double getInterestRate() {
        return interestRate;
    }

    @Override
    public void withdraw(double amount) throws InsufficientFundsException {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount.");
            return;
        }
        if (amount <= balance) {
            balance -= amount;
            addTransaction(TransactionType.WITHDRAWAL, amount, "Withdrawal from Saving");
            System.out.println("Successfully withdrew from Saving: $" + amount);
        } else {
            throw new InsufficientFundsException("Insufficient funds in Saving Account. Available: $" + balance);
        }
    }

    public void applyInterest() {
        double interest = balance * interestRate;
        balance += interest;
        addTransaction(TransactionType.INTEREST, interest, "Interest application (" + (interestRate * 100) + "%)");
        System.out.println("Interest applied: $" + interest + ". New balance: $" + balance);
    }

    @Override
    public String toString() {
        return "Saving Account [ID: " + accountId + ", Balance: $" + String.format("%.2f", balance)
                + ", Interest Rate: " + (interestRate * 100) + "%]";
    }
}
