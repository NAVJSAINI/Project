package src;

public class TestBankSystem {
    public static void main(String[] args) {
        BankSystem bank = new BankSystem();

        CheckingAccount acct1 = new CheckingAccount("Bob", 2001, 1000.0);
        bank.addAccount(acct1);

        acct1.deposit(500.0);
        Transaction tx1 = new Transaction(1, "deposit", 500.0, acct1.getAccountNumber());
        bank.recordTransaction(tx1);

        acct1.withdraw(200.0);
        Transaction tx2 = new Transaction(2, "withdrawal", 200.0, acct1.getAccountNumber());
        bank.recordTransaction(tx2);

        System.out.println("Transactions for account " + acct1.getAccountNumber() + ":");
        for (Transaction t : bank.listTransactions(acct1.getAccountNumber())) {
            System.out.println(t);
        }
    }
}
