import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaction {
    private static int nextId = 1000;
    private final int transactionId;
    private final LocalDateTime timestamp;
    private final TransactionType type;
    private final double amount;
    private final String description;

    public Transaction(TransactionType type, double amount, String description) {
        this.transactionId = nextId++;
        this.timestamp = LocalDateTime.now();
        this.type = type;
        this.amount = amount;
        this.description = description;
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return String.format("[%s] ID: %d | %-12s | Amount: $%8.2f | %s",
                timestamp.format(formatter), transactionId, type, amount, description);
    }
}
