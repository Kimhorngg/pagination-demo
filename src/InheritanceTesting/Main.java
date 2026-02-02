package InheritanceTesting;

public class Main {
    public static void main(String[] args) {
        SavingAccount savingaccount = new SavingAccount(200,"Zhang lurang",0.05);
        System.out.println("Current balance: "+ savingaccount.getBalance());
        savingaccount.addInterest();
        System.out.println("After add interest: "+savingaccount.getBalance());
        System.out.println("Owner name: "+savingaccount.getOwnerName());

        CreditCardAccount creditCardAccount = new CreditCardAccount(50,500,"Edward Martin");
        System.out.println("Balance: "+creditCardAccount.getBalance());
        creditCardAccount.withdraw(49);
        System.out.println("After deposit: "+creditCardAccount.getBalance());
        System.out.println("Balance: "+creditCardAccount.getBalance());


    }
}
