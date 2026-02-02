import java.util.Scanner;

public class userInputWithScanner {
    public static void main(String[] args) {
        //ClassName objectName = new Constructor();
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int numberInput = scanner.nextInt();

        System.out.print("Enter a float number: ");
        float number = Float.parseFloat(scanner.nextLine());

        System.out.print("Enter a full name: ");
        String fullName =scanner.nextLine();
        System.out.println("User input number: "+numberInput);
        System.out.println("User input float number: "+number);
        System.out.println("User input number: "+fullName);
    }
}
