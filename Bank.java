import java.util.ArrayList;

public class Bank {
    private ArrayList<Customer> customers = new ArrayList<>();

    public void addCustomer(int id, String name) {
        Customer customer = new Customer(id, name);
        customers.add(customer);
        System.out.println("Customer [ID: " + id + ", Name: " + name + "] added successfully!");
    }

    public boolean removeCustomer(int id) {
        Customer toRemove = findCustomerById(id);
        if (toRemove != null) {
            customers.remove(toRemove);
            System.out.println("Customer removed successfully.");
            return true;
        }
        System.out.println("Customer not found.");
        return false;
    }

    public Customer findCustomerById(int id) {
        for (Customer c : customers) {
            if (c.getCustomerId() == id) {
                return c;
            }
        }
        return null;
    }

    public void performTransfer(int fromId, int toId, double amount) throws BankException {
        Customer fromCustomer = findCustomerById(fromId);
        Customer toCustomer = findCustomerById(toId);

        if (fromCustomer == null || toCustomer == null) {
            throw new BankException("One or both customers not found.");
        }

        if (fromCustomer.getCheckingAccounts().isEmpty() || toCustomer.getCheckingAccounts().isEmpty()) {
            throw new BankException("Both customers must have a checking account for this quick transfer.");
        }

        CheckingAccount fromAcc = fromCustomer.getCheckingAccounts().get(0);
        CheckingAccount toAcc = toCustomer.getCheckingAccounts().get(0);

        try {
            fromAcc.withdraw(amount);
            toAcc.deposit(amount);

            // Log specific transfer info
            fromAcc.addTransaction(TransactionType.TRANSFER_OUT, amount, "Transfer to " + toCustomer.getCustomerName());
            toAcc.addTransaction(TransactionType.TRANSFER_IN, amount,
                    "Transfer from " + fromCustomer.getCustomerName());

            System.out.println("Transfer of $" + amount + " from " + fromCustomer.getCustomerName() + " to "
                    + toCustomer.getCustomerName() + " completed.");
        } catch (InsufficientFundsException e) {
            throw new BankException("Transfer failed: " + e.getMessage());
        }
    }

    public void displayCustomerDetails(int id) {
        Customer c = findCustomerById(id);
        if (c != null) {
            System.out.println("\n=== Customer Details ===");
            System.out.println(c);
            System.out.println("--- Accounts ---");
            for (CheckingAccount ca : c.getCheckingAccounts()) {
                System.out.println(ca);
            }
            for (SavingAccount sa : c.getSavingAccounts()) {
                System.out.println(sa);
            }
        } else {
            System.out.println("Customer with ID " + id + " not found.");
        }
    }

    public void displayAllCustomers() {
        if (customers.isEmpty()) {
            System.out.println("No customers in the system.");
        } else {
            System.out.println("\n--- All Customers ---");
            for (Customer c : customers) {
                System.out.println(c);
            }
        }
    }

    public ArrayList<Customer> getCustomers() {
        return customers;
    }
}
