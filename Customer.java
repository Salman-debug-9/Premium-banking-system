import java.util.ArrayList;

public class Customer {
    private int customerId;
    private String customerName;

    private ArrayList<CheckingAccount> checkingAccounts = new ArrayList<>();
    private ArrayList<SavingAccount> savingAccounts = new ArrayList<>();

    public Customer() {
        this.customerId = 0;
        this.customerName = "Unknown";
    }

    public Customer(int customerId, String customerName) {
        this.customerId = customerId;
        this.customerName = customerName;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public int getCustomerId() {
        return customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void addCheckingAccount(double initialBalance) {
        checkingAccounts.add(new CheckingAccount(initialBalance));
        System.out.println("Checking account added with balance: $" + initialBalance);
    }

    public void addSavingAccount(double initialBalance) {
        savingAccounts.add(new SavingAccount(initialBalance));
        System.out.println("Saving account added with balance: $" + initialBalance);
    }

    public ArrayList<CheckingAccount> getCheckingAccounts() {
        return checkingAccounts;
    }

    public ArrayList<SavingAccount> getSavingAccounts() {
        return savingAccounts;
    }

    @Override
    public String toString() {
        return "Customer [ID: " + customerId + ", Name: " + customerName +
                ", Checking Accounts: " + checkingAccounts.size() +
                ", Saving Accounts: " + savingAccounts.size() + "]";
    }
}
