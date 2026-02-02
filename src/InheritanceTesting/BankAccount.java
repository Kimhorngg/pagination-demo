package InheritanceTesting;

public class BankAccount {
    protected double balance;
    private String ownerName;

    public BankAccount(){
    }
    public BankAccount(double balance, String ownerName){
        this.balance = balance;
        this.ownerName = ownerName;
    }
    public double getBalance() {
        return balance;
    }
    public void setBalance(double balance) {
        this.balance = balance;
    }
    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public void deposit(double amount){
        if(amount < 0){
            System.out.println("Invalid amount");
            return;
        }
        balance += amount;
    }
    public void withdraw(double amount){
        if(amount > balance || amount < 0){
            System.out.println("Invalid amount");
            return;
        }
        balance -= amount;
    }



}
