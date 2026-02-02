package InheritanceTesting;

public class SavingAccount extends BankAccount{
    private double interestRate;

    public SavingAccount(){}
    public SavingAccount(double balance, String ownerName, double interestRate) {
        super(balance, ownerName);
        this.interestRate = interestRate;
    }

    public void addInterest() {
        // balance += balance * interestRate;
        balance = balance + (balance * interestRate);
    }


}
