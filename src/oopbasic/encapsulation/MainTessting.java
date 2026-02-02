package oopbasic.encapsulation;

public class MainTessting {
    public static void main(String[] args) {
        BankAccount bankAccount = new BankAccount();
        bankAccount.deposit(20.0);
        System.out.println("Show balance: "+  bankAccount.showBalance());
    }
}
