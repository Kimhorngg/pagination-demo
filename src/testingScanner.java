import java.util.Scanner;

public class testingScanner {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

//        System.out.print("Enter your Employee ID: ");
//        int ID = Integer.parseInt(scanner.nextLine());
//        System.out.print("Enter your Employee Name: ");
//        String name = scanner.nextLine();
//        System.out.print("Enter your Hourly Rate: ");
//        double hourlyRate = Double.parseDouble(scanner.nextLine());
//        System.out.print("Enter your Hours Worked: ");
//        int hourWorked = Integer.parseInt(scanner.nextLine());
//
//        System.out.printf("""
//                Employee ID: %d
//                Employee Name: %s
//                Hourly Rate: %.2f
//                Hours Worked: %d
//                Total Salary: %.2f
//                """,ID,name,hourlyRate, hourWorked, hourlyRate * hourWorked);


//        System.out.print("Enter your Drink name: ");
//        String drinkName = scanner.nextLine();
//        System.out.print("Enter your quantity: ");
//        int Qty = Integer.parseInt(scanner.nextLine());
//        System.out.print("Enter your price per cup: ");
//        float price = Float.parseFloat(scanner.nextLine());
//        System.out.printf("""
//                ---Receipt--
//                Drink name: %s
//                Quantity: %d
//                Price per cup: %.2f
//                Total: %.2f
//                """,drinkName,Qty,price,Qty*price);

//        Student Name (String)
//
//                Student ID (int)
//
//        Score in Math (double)
//
//        Score in English (double)
//
//        Score in Science (double)
        System.out.print("Enter your student name: ");
        String name = scanner.nextLine();
        System.out.print("Enter your student ID: ");
        int ID = Integer.parseInt(scanner.nextLine());
        System.out.print("Enter your Math Score: ");
        double mathScore = Double.parseDouble(scanner.nextLine());
        System.out.print("Enter your English Score: ");
        double englishScore = Double.parseDouble(scanner.nextLine());
        System.out.print("Enter your Science Score: ");
        double scienceScore = Double.parseDouble(scanner.nextLine());
        double Total = mathScore+englishScore+scienceScore;
        System.out.printf("""
                Student name: %s
                Student ID: %d
                Your Math Score: %.2f
                Your English Score: %.2f
                Your Science Score: %.2f
                Total Score: %.2f
                Average Score: %.2f
                """, name,ID,mathScore,englishScore,scienceScore,Total,Total / 3 );
    }
}
