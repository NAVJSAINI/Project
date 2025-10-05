package src;

public class TestTransaction {
    public static void main(String[] args) {
        Transaction tx1 = new Transaction(1, "deposit", 200.0, 1001);
        System.out.println(tx1);

        Transaction tx2 = new Transaction(2, "withdrawal", 50.0, 1001);
        System.out.println(tx2);
    }
}
