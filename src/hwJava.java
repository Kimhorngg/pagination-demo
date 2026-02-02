import java.util.Scanner;

public class hwJava {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the value 1: ");
        double num1 = Double.parseDouble(scanner.nextLine());
        System.out.print("Enter the value 2: ");
        double num2 = Double.parseDouble(scanner.nextLine());
        System.out.println("""
                =======[[ Simple Calculator ]]=======
                1.Add
                2.Minus
                3.Multiply
                4.Divide
                """);
        System.out.print("Choose between 1-4: ");
        int option = Integer.parseInt(scanner.nextLine());
        switch (option){
            case 1:
                System.out.print("Result: "+ (num1 + num2));
                break;
            case 2:
                System.out.print("Result: "+ (num1 - num2));
                break;
            case 3:
                System.out.print("Result: "+ (num1 * num2));
                break;
            case 4:
                if(num2 == 0){
                    System.out.print("Cannot divided by zero!");
                }else {
                    System.out.printf("Result: %.2f ", (num1 / num2));
                }
                break;
            default:
                System.out.println("Invalid Option");
        }
    }
}
