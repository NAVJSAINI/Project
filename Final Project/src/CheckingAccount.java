package src;

public class CheckingAccount extends Account {

    public CheckingAccount(String accountHolderName, int accountNumber, double balance) {
        super(accountHolderName, accountNumber, balance);
    }

    @Override
    public boolean withdraw(double amount) {
        if (amount <= 0) {
            return false;
        }
        if (amount <= getBalance()) {
            setBalance(getBalance() - amount);
            return true;
        } else {
            // insufficient funds
            return false;
        }
    }
}