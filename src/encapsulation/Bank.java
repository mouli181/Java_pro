package encapsulation;

public class Bank {
    private int balance;

    public void setBalance(int balance){
        this.balance = balance;
    }

    public void getBalance(){
        System.out.println("Balance is " + balance);
    }

    public void deposit(int amount){
        balance += amount;
    }

    public void withdraw(int amount){
        if(amount < balance){
            balance -= amount;
        }
        else{
            System.out.println("Insufficient balance");
        }

    }
}
