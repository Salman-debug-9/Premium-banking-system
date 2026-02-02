# Premium Banking System

A robust, modular, and feature-rich Java banking application. This project demonstrates advanced Object-Oriented Programming (OOP) concepts, custom exception handling, and a professional CLI-based user interface.

## 🚀 Key Features

- **Multi-Account Management**: Customers can own multiple Checking and Saving accounts.
- **Transaction Tracking**: Every deposit, withdrawal, and transfer is logged with a unique ID and timestamp.
- **Inter-Customer Transfers**: Securely transfer funds between different customers' accounts.
- **Interest System**: Automated interest application for Saving accounts.
- **Custom Exception Handling**: Robust error management (e.g., `InsufficientFundsException`) to prevent system crashes.
- **Professional CLI**: A clean, menu-driven interface for seamless user interaction.
- **Account Statements**: Full history logs for every account, including balance summaries.

## 📁 Project Structure

| Component | Description |
| :--- | :--- |
| **`RunMain.java`** | The entry point of the application. |
| **`BankUI.java`** | Handles all user interaction and menu logic. |
| **`Bank.java`** | Core engine managing customers and global transactions. |
| **`Customer.java`** | Stores customer details and their associated accounts. |
| **`Account.java`** | Abstract base class for financial accounts. |
| **`CheckingAccount.java`** | Specialized account for frequent transactions. |
| **`SavingAccount.java`** | Earns interest over time with specific rules. |
| **`Transaction.java`** | Model for individual activity logs. |
| **`BankException.java`** | Custom exception hierarchy for banking operations. |

## 🛠️ Tech Stack

- **Language**: Java 11+
- **Paradigm**: Object-Oriented Programming
- **Tools**: Java Scanner, ArrayList, LocalDateTime, Custom Exceptions

## 📋 How to Run

1.  **Clone the repository** (or ensure all `.java` files are in one folder).
2.  **Compile the code**:
    ```powershell
    javac *.java
    ```
3.  **Run the application**:
    ```powershell
    java RunMain
    ```

## 💻 Example Usage

1.  **Add a Customer**: Choose option `1` and enter the ID and Name.
2.  **Open an Account**: Follow the prompt to create a Checking/Saving account.
3.  **Deposit Money**: Use option `4` to add funds to an account.
4.  **Transfer**: Use option `5` to move money between customers.
5.  **View Statement**: Use option `6` to see the full transaction history.

