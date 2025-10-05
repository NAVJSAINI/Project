package src;

// BankSystem.java
import java.util.ArrayList;

public class BankSystem {
    private ArrayList<Account> accounts;
    private ArrayList<Transaction> transactions;
    private int nextAccountNumber;
    private int nextTransactionId;

    public BankSystem() {
        accounts = new ArrayList<>();
        transactions = new ArrayList<>();
        nextAccountNumber = 1001; // starting account number
        nextTransactionId = 1;
    }

    // create and register a CheckingAccount
    public CheckingAccount createCheckingAccount(String holderName, double initialBalance) {
        int acctNum = nextAccountNumber++;
        CheckingAccount acct = new CheckingAccount(holderName, acctNum, initialBalance);
        accounts.add(acct);
        return acct;
    }

    public void addAccount(Account acct) {
        accounts.add(acct);
    }

    public Account findAccount(int acctNum) {
        for (Account a : accounts) {
            if (a.getAccountNumber() == acctNum) return a;
        }
        return null;
    }

    public int getNextTransactionId() {
        return nextTransactionId++;
    }

    public void recordTransaction(Transaction tx) {
        transactions.add(tx);
    }

    public ArrayList<Transaction> listTransactions(int acctNum) {
        ArrayList<Transaction> out = new ArrayList<>();
        for (Transaction t : transactions) {
            if (t.getAccountNumber() == acctNum) out.add(t);
        }
        return out;
    }
}
