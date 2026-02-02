package InheritanceTesting;

public class CreditCardAccount extends BankAccount{
    private double creditLimit;
    CreditCardAccount(){}
    CreditCardAccount(double creditLimit,double balance, String ownerName){
        super(balance, ownerName);
        this.creditLimit = creditLimit;
    }
    @Override
    public void withdraw (double amount){
        if(amount > balance || amount < 0 || amount > creditLimit){
            System.out.println("Invalid amount");
            return;
        }
        balance-= amount;
    }

    public double getCreditLimit() {
        return creditLimit;
    }

    public void setCreditLimit(double creditLimit) {
        this.creditLimit = creditLimit;
    }
}
