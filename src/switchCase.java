import java.util.Scanner;

public class switchCase {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Choose one option (1 - 4): ");
        int option = scanner.nextInt();

        switch (option) {
            case 1:
                System.out.println("Option 1");
                break;
            case 2:
                System.out.println("Option 2");
            case 3:
                System.out.println("Option 2");
                break;
            case 4:
                System.out.println("Option 2");
                break;
            default:
                System.out.println("Invalid Option");
        }
    }
}
