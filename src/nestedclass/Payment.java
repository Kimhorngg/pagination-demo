package nestedclass;


public class Payment {

    void pay(double amount){

       class AmountValidator{
           boolean isValid(){
               if (amount < 0 || amount > 1000){
                   return false;
               }else{
                   return true;
               }

           }
       }

       AmountValidator amountValidator = new AmountValidator();
       if (amountValidator.isValid()){
           System.out.println("Payment success");
       }else{
           System.out.println("Payment failed");
       }


    }

    public static void main(String[] args) {
       Payment payment = new Payment();
       payment.pay(2);
    }


}
