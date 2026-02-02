import java.util.Scanner;

public class Loop {
    public static void main(String[] args) {
        //step 1: initial expression
        //steo 2: test expression
        //step 3: code execites if test expression returns true
        //step 4:


        //for loop syntax:
        //for (initialExpression; testExpression; updateExpression) {
        //// body of the loop
        //}

//        for (int i = 0; i < 10 ; i++){
//            System.out.println("Hi");
//        }
//        int factorial = 1;
//        for(int i = 1; i <= 5 ; i++){
//             factorial *= i;
//        }
//        System.out.println("sum of * = " +factorial);
//
//        int sum = 0;
//        for(int i = 0; i <= 10 ; i++){
//            sum+=i;
//        }
//        System.out.println("sum of + = "+sum);

//       Testing
        Scanner scanner = new Scanner(System.in);
//        System.out.print("Enter the number u wanna loop:");
//        int length =scanner.nextInt();
//
//        int sum = 0;
//        for( int i = 0; i < length; i++){
//            System.out.print("Enter "+ (i+1) + " number to sum: ");
//            int num = scanner.nextInt();
//            sum += num;
//        }
//        System.out.print("Sum: "+ sum);


        //while loop:
//        System.out.print("Enter number of loop(s): ");
//        int length = scanner.nextInt();
//        int sum = 0;
//
//        while (length > 0) {
//            System.out.print("Enter value: ");
//            int value = scanner.nextInt();
//            sum += value;
//            length--;
//        }

//        System.out.println(sum);

//        while (true) {
//            System.out.println("""
//                ==== [ Calculator ] ====
//                1. Add
//                2. Minus
//                3. Multiply
//                4. Divide
//                0. Exit""");
//            System.out.print("Enter an option: ");
//            char option = scanner.next().charAt(0);
//
//            if (option == '0') {
//                break;
//            }
//        }

//        int a = 5;
//        do{
//            System.out.println("This is do while-loop");
//            a--;
//        }while (a > 0);

        //do-while loop

//        String username, password;
//        int attempts = 3;
//
//        do{
//            if (attempts == 0){
//                break;
//            }else{
//                System.out.println("You have "+attempts + " left.");
//            }
//            System.out.print("Enter username: ");
//            username = scanner.nextLine();
//            System.out.print("Enter password: ");
//            password= scanner.nextLine();
//            attempts--;
//        }
//        while(!username.equals("admin") || !password.equals("admin123"));
//        System.out.print("You have login sucessfully.");


        //continue and break
//        for( int i = 0; i < 10; i++){
//            if (i%2 == 0) {
//               continue;
//
//            }
//            System.out.print(i+ " ");
//
//        }

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 12; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

    }
}
