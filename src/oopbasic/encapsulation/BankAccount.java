package oopbasic.encapsulation;

public class BankAccount {
    private double balance;
    private String ownerName;

    BankAccount() {
    }
    BankAccount(double balance, String ownerName) {
        this.balance=balance;
        this.ownerName=ownerName;
    }
    public void deposit (double amount){
        balance += amount;
    }
    public void withdraw(double amount){
        balance -= amount;
    }
    public double showBalance(){
        return balance;
    }
    public String showOwner(){
        return ownerName;
    }


}
