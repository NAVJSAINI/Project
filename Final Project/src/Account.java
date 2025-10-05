package src;

// Account.java
public abstract class Account {
    private String accountHolderName;
    private int accountNumber;
    private double balance;

    public Account(String accountHolderName, int accountNumber, double balance) {
        this.accountHolderName = accountHolderName;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    // Deposit (returns true if successful)
    public boolean deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            return true;
        } else {
            return false;
        }
    }

    // Abstract withdraw returns boolean to indicate success/failure
    public abstract boolean withdraw(double amount);

    // Getters
    public String getAccountHolderName() { return accountHolderName; }
    public int getAccountNumber() { return accountNumber; }
    public double getBalance() { return balance; }

    // allow subclasses to update balance
    protected void setBalance(double balance) { this.balance = balance; }

    @Override
    public String toString() {
        return "Account{Holder='" + accountHolderName + "', Number=" + accountNumber + ", Balance=" + balance + "}";
    }
}
