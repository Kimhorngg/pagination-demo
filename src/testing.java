import java.util.Scanner;

public class testing {
    public static void main(String[] args) {
//        className objectName = new constructor
        Scanner scanner = new Scanner(System.in);

//        System.out.print("Enter you Product ID: ");
//        int numberInput = scanner.nextInt();
//        System.out.print("Enter you Product Price: ");
//        float Price= scanner.nextFloat();
//        System.out.print("Enter you Product Qty: ");
//        int Qty= scanner.nextInt();
//        scanner.nextLine();
//        float Total = Qty* Price;
//        System.out.print("Enter you Product Name: ");
//        String yourName = scanner.nextLine();
//        System.out.println("Product Name: "+yourName);
//        System.out.println("Product ID: "+numberInput);
//        System.out.println("Product Price: "+Price);
//        System.out.println("Product Qty: "+Qty);
//        System.out.println("Total: "+Total);

        //Answer from teacher

//        System.out.print("Enter product id: ");
//        int id = Integer.parseInt(scanner.nextLine());
//
//        System.out.print("Enter product name: ");
//        String name = scanner.nextLine();
//
//        System.out.print("Enter product price: ");
//        double price = Double.parseDouble(scanner.nextLine());
//
//        System.out.print("Enter product qty: ");
//        int qty = Integer.parseInt(scanner.nextLine());
//
//        System.out.printf("""
//                Product ID : %d
//                Product Name : %s
//                Product Price : %.2f
//                Product qty : %d
//                Total : %.2f
//                """, id, name, price, qty, price*qty);


//        Exercise 1
//        System.out.print("Enter the student name: ");
//        String name = scanner.nextLine();
//        System.out.print("Enter the age: ");
//        int age = Integer.parseInt(scanner.nextLine());
//        System.out.print("Enter your grade: ");
//        double grade = Double.parseDouble(scanner.nextLine());
//
//        System.out.printf("""
//                Student name: %s
//                Age: %d
//                Grade: %.2f
//
//                """, name,age,grade);

        // Declare and create a 2D array with 3 rows and 3 columns
        int[][] marks = new int[3][3];

        // Now assign values manually
        marks[0][0] = 90;  // Student 1 - English
        marks[0][1] = 70;  // Student 1 - Math
        marks[0][2] = 84;  // Student 1 - Science

        marks[1][0] = 75;  // Student 2 - English
        marks[1][1] = 77;  // Student 2 - Math
        marks[1][2] = 89;  // Student 2 - Science

        marks[2][0] = 79;  // Student 3 - English
        marks[2][1] = 93;  // Student 3 - Mat-=ph
        marks[2][2] = 83;  // Student 3 - Science

        System.out.print(marks[0][1]);


//        Exercise 2
            int[][] scores = {
                    {90, 70, 84},  // Student 1: Eng=90, Math=70, Sci=84
                    {75, 77, 89},  // Student 2
                    {79, 93, 83}   // Student 3
            };

    }}

