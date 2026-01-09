package encapsulation;

public class Account {
    public static void main(String[] args) {
        Bank b = new Bank();
        b.setBalance(2000);
        b.getBalance();
        b.deposit(5000);
        b.getBalance();
        b.withdraw(6000);
        b.getBalance();
        b.withdraw(2000);
        b.getBalance();
    }
}
