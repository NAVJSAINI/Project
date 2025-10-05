package src;
public class TestAccount {
    public static void main(String[] args) {
        CheckingAccount acct1 = new CheckingAccount("Alice", 1001, 500.0);

        System.out.println(acct1);
        acct1.deposit(200.0);
        System.out.println("After deposit: " + acct1.getBalance());

        acct1.withdraw(100.0);
        System.out.println("After withdrawal: " + acct1.getBalance());

        acct1.withdraw(700.0); // should show insufficient funds
    }
}
