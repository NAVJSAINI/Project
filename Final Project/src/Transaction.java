package src;

// Transaction.java
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaction {
    private int transactionID;
    private String type; // "Deposit" or "Withdrawal"
    private double amount;
    private String dateTime; // formatted
    private int accountNumber;

    public Transaction(int transactionID, String type, double amount, int accountNumber) {
        this.transactionID = transactionID;
        this.type = type;
        this.amount = amount;
        this.accountNumber = accountNumber;
        this.dateTime = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    }

    public int getTransactionID() { return transactionID; }
    public String getType() { return type; }
    public double getAmount() { return amount; }
    public String getDateTime() { return dateTime; }
    public int getAccountNumber() { return accountNumber; }

    @Override
    public String toString() {
        return "TX#" + transactionID + " [" + dateTime + "] " + type + " $" + amount + " (Acct " + accountNumber + ")";
    }
}
