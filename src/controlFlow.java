import java.util.Scanner;

public class controlFlow {
    public static void main(String[] args) {
        // if else statement
//        int a = 1;
//        int b = 2;
//
//        if (!(b > a && b > 0)){
//            System.out.println("Passed");
//        }
//        else{
//            System.out.println("The condition is false");
//        }
//        System.out.println("This is out of the block");
//
        Scanner scanner = new Scanner(System.in);
//        System.out.print("Enter username: ");
//        String username = scanner.nextLine();
//        System.out.print("Enter your password: ");
//        String password = scanner.nextLine();
//        // In Java, you cannot compare strings using == or !=.
//        //Those compare memory addresses, not the actual text.
//        if (!username.equals("kimhorng") || !password.equals("kimmhorngg123")) {
//            System.out.print("Username or password is not correct");
//        }else{
//            System.out.print("Login successful");
//        }

//        Exercise
//        System.out.print("Enter a number: ");
//        int num = Integer.parseInt(scanner.nextLine());
//
//        if( num > 0 && num < 10 ){
//            System.out.print("This is true.");
//        }else{
//            System.out.println("This is false.");
//        }

        // if...else if statement
//        System.out.print("Enter a number: ");
//        int num1 = Integer.parseInt(scanner.nextLine());
//
//        if( num1 > 0 && num < 10 ){
//            System.out.print("This is true.");
//        }else if ( num1 < 20 ){
//            System.out.println("This is under 20");
//        }else if( num1 < 30){
//            System.out.println("This is under 30");
//        }else{
//            System.out.println("This is else block");
//        }
        System.out.print("Enter your IT score: ");
        double ITScore = Double.parseDouble(scanner.nextLine());
        System.out.print("Enter your English score: ");
        double EnglishScore = Double.parseDouble(scanner.nextLine());
        System.out.print("Enter your Math score: ");
        double MathScore = Double.parseDouble(scanner.nextLine());
        double total = ITScore + EnglishScore + MathScore;
        double Average = total /3;
        System.out.printf("""
                ---------
                Your IT Score: %.2f
                Your English Score: %.2f
                Your Math Score: %.2f
                """,ITScore,EnglishScore,MathScore);
        if (Average >= 90){
            System.out.print("You got grade A");
        }else if( Average >= 80){
            System.out.print("You got grade B");
        }else if( Average >= 70) {
            System.out.print("You got grade C");
        }else if( Average >= 60) {
            System.out.print("You got grade D");
        }else if( Average >= 50) {
            System.out.print("You got grade E");
        }else{
            System.out.print("You fail the exam, u got F");
        }
    }




}
