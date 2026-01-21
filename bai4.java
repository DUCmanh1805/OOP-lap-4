class Account {
    private String id;
    private String name;
    private int balance;

    public Account(String id, String name, int balance) {
        this.id = id;
        this.name = name;
        this.balance = balance;
    }

    public String getID() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getBalance() {
        return balance;
    }

    public void credit(int amount) {
        balance = balance + amount;
    }

    public void debit(int amount) {
        balance = balance - amount;
    }

    public void transferTo(Account account, int amount) {
        balance = balance - amount;
        account.balance = account.balance + amount;
    }
}
public class MainAccount {
    public static void main(String[] args) {
        Account a = new Account("A001", "An", 1000);
        Account b = new Account("A002", "Binh", 500);

        a.credit(200);
        a.debit(100);
        a.transferTo(b, 300);

        System.out.println(a.getBalance());
        System.out.println(b.getBalance());
    }
}
