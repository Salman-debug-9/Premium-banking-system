import java.util.Scanner;
import java.util.InputMismatchException;

public class BankUI {
    private static Scanner scanner = new Scanner(System.in);
    private Bank bank;

    public BankUI(Bank bank) {
        this.bank = bank;
    }

    public void start() {
        boolean running = true;
        printHeader();

        while (running) {
            printMainMenu();
            int choice = readInt("Select an option: ");

            switch (choice) {
                case 1:
                    addNewCustomer();
                    break;
                case 2:
                    removeCustomer();
                    break;
                case 3:
                    findCustomer();
                    break;
                case 4:
                    manageTransactions();
                    break;
                case 5:
                    performTransfer();
                    break;
                case 6:
                    viewStatement();
                    break;
                case 7:
                    bank.displayAllCustomers();
                    break;
                case 8:
                    running = false;
                    System.out.println("\n[***] Thank you for using Premium Bank. Goodbye! [***]");
                    break;
                default:
                    System.out.println("(!) Invalid choice.");
            }
        }
    }

    private void printHeader() {
        System.out.println("\n******************************************");
        System.out.println("*     Premium BANKING SYSTEM     *");
        System.out.println("******************************************");
    }

    private void printMainMenu() {
        System.out.println("\n[MENU] MAIN MENU");
        System.out.println("1. Add New Customer");
        System.out.println("2. Remove Customer");
        System.out.println("3. Find Customer / Details");
        System.out.println("4. Deposit / Withdraw");
        System.out.println("5. Transfer Money");
        System.out.println("6. View Account Statement");
        System.out.println("7. List All Customers");
        System.out.println("8. Exit");
    }

    private void addNewCustomer() {
        int id = readInt("Enter New Customer ID: ");
        System.out.print("Enter Customer Name: ");
        String name = scanner.nextLine();
        bank.addCustomer(id, name);

        Customer c = bank.findCustomerById(id);
        System.out.print("Create initial account? (y/n): ");
        if (scanner.nextLine().equalsIgnoreCase("y")) {
            System.out.print("Type (checking/saving): ");
            String type = scanner.nextLine();
            double balance = readDouble("Initial balance: ");
            if (type.equalsIgnoreCase("checking"))
                c.addCheckingAccount(balance);
            else
                c.addSavingAccount(balance);
        }
    }

    private void removeCustomer() {
        int id = readInt("Enter Customer ID to remove: ");
        bank.removeCustomer(id);
    }

    private void findCustomer() {
        int id = readInt("Enter Customer ID: ");
        bank.displayCustomerDetails(id);
    }

    private void performTransfer() {
        int fromId = readInt("Source Customer ID: ");
        int toId = readInt("Destination Customer ID: ");
        double amount = readDouble("Amount to transfer: ");
        try {
            bank.performTransfer(fromId, toId, amount);
        } catch (BankException e) {
            System.out.println("(!) Error: " + e.getMessage());
        }
    }

    private void viewStatement() {
        int id = readInt("Customer ID: ");
        Customer c = bank.findCustomerById(id);
        if (c == null) {
            System.out.println("(!) Customer not found.");
            return;
        }
        System.out.println("1. Checking Account Statement");
        System.out.println("2. Saving Account Statement");
        int choice = readInt("Select account: ");
        if (choice == 1 && !c.getCheckingAccounts().isEmpty()) {
            c.getCheckingAccounts().get(0).printStatement();
        } else if (choice == 2 && !c.getSavingAccounts().isEmpty()) {
            c.getSavingAccounts().get(0).printStatement();
        } else {
            System.out.println("(!) Account not found.");
        }
    }

    private void manageTransactions() {
        int id = readInt("Customer ID: ");
        Customer c = bank.findCustomerById(id);
        if (c == null) {
            System.out.println("(!) Customer not found.");
            return;
        }
        System.out.println("1. Checking Account\n2. Saving Account");
        int accChoice = readInt("Select account type: ");
        System.out.println("1. Deposit\n2. Withdraw");
        if (accChoice == 2)
            System.out.println("3. Apply Interest");
        int transChoice = readInt("Action: ");

        if (transChoice == 3 && accChoice == 2) {
            c.getSavingAccounts().get(0).applyInterest();
            return;
        }

        double amount = readDouble("Amount: ");
        try {
            if (accChoice == 1) {
                if (c.getCheckingAccounts().isEmpty())
                    throw new BankException("No checking account.");
                CheckingAccount acc = c.getCheckingAccounts().get(0);
                if (transChoice == 1)
                    acc.deposit(amount);
                else
                    acc.withdraw(amount);
            } else {
                if (c.getSavingAccounts().isEmpty())
                    throw new BankException("No saving account.");
                SavingAccount acc = c.getSavingAccounts().get(0);
                if (transChoice == 1)
                    acc.deposit(amount);
                else
                    acc.withdraw(amount);
            }
        } catch (Exception e) {
            System.out.println("(!) Error: " + e.getMessage());
        }
    }

    private int readInt(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                int val = scanner.nextInt();
                scanner.nextLine();
                return val;
            } catch (InputMismatchException e) {
                System.out.println("(!) Invalid number.");
                scanner.nextLine();
            }
        }
    }

    private double readDouble(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                double val = scanner.nextDouble();
                scanner.nextLine();
                return val;
            } catch (InputMismatchException e) {
                System.out.println("(!) Invalid decimal.");
                scanner.nextLine();
            }
        }
    }
}
