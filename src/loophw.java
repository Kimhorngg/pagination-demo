import java.util.Scanner;

public class loophw {
    public static void main(String[] args) {
        Scanner scanner= new Scanner(System.in);
        while (true) {
        System.out.print("Enter a number (0-9) or -1 to exit: ");
        int num = scanner.nextInt();

        if (num == -1) {
        System.out.println("Exit the program");
        break;
    }
        int middle = 9/2;
        switch(num) {

            case 0:
//                int mid = 9/2;
                for (int i = 0; i < 9; i++) {
                    for (int j = 0; j < 12; j++) {
                        if (i == 0 || i == 8) {
                            System.out.print("*");
                        } else if (j == 0 || j == 11) {
                            System.out.print("*");
                        } else {
                            System.out.print(" ");
                        }
                    }
                    System.out.println();
                }
                break;
            case 1:
//                int mid = 9/2;
                for (int i = 0; i < 9; i++) {
                    for (int j = 0; j < 12; j++) {
                        if (i > 10) {
                            System.out.print("*");
                        } else if ((j == 3)) {
                            System.out.print("*");
                        } else {
                            System.out.print(" ");
                        }
                    }
                    System.out.println();
                }
                break;
            case 2:
//                int middle = 9/2;
                for (int i = 0; i < 9; i++) {
                    for (int j = 0; j < 12; j++) {
                        if (i == 0 || i == middle || i == 8) {
                            System.out.print("*");
                        } else if ((i < middle && j == 11) || (i > middle && j == 0)) {
                            System.out.print("*");
                        } else {
                            System.out.print(" ");
                        }
                    }
                    System.out.println();
                }
                break;
            case 3:
//                int mid = 9/2;
                for (int i = 0; i < 9; i++) {
                    for (int j = 0; j < 12; j++) {
                        if (i == 0 || i == middle || i == 8) {
                            System.out.print("*");
                        } else if ((i < middle && j == 11) || (i > middle && j == 11)) {
                            System.out.print("*");
                        } else {
                            System.out.print(" ");
                        }
                    }
                    System.out.println();
                }
                break;
            case 4:
//                int mid = 9/2;
                for (int i = 0; i < 9; i++) {
                    for (int j = 0; j < 12; j++) {
                        if (i == middle) {
                            System.out.print("*");
                        } else if ((i < middle && j == 9) || (i > middle && j == 9)) {
                            System.out.print("*");
                        } else if ((i < middle && j == 0)) {
                            System.out.print("*");
                        } else {
                            System.out.print(" ");
                        }
                    }
                    System.out.println();
                }
                break;
            case 5:
//                int mid = 9/2;
                for (int i = 0; i < 9; i++) {
                    for (int j = 0; j < 12; j++) {
                        if ((i == 0 || i == middle || i == 8)) {
                            System.out.print("*");
                        } else if ((i < middle && j == 0) || (i > middle && j == 11)) {
                            System.out.print("*");
                        } else {
                            System.out.print(" ");
                        }
                    }
                    System.out.println();
                }
                break;
            case 6:
//                int mid = 9/2;
                for (int i = 0; i < 9; i++) {
                    for (int j = 0; j < 12; j++) {
                        if ((i == 0 || i == middle || i == 8)) {
                            System.out.print("*");
                        } else if ((i < middle && j == 0) || (i > middle && j == 11) || (i > middle && j == 0)) {
                            System.out.print("*");
                        } else {
                            System.out.print(" ");
                        }
                    }
                    System.out.println();
                }
                break;
            case 7:
//                int mid = 9/2;
                for (int i = 0; i < 9; i++) {
                    for (int j = 0; j < 12; j++) {
                        if (i == 0 || (i == middle && j == 11)) {
                            System.out.print("*");
                        } else if (i < middle && (j == 0 || j == 11)) {
                            System.out.print("*");
                        } else if (i > middle && j == 11) {
                            System.out.print("*");
                        } else {
                            System.out.print(" ");
                        }
                    }
                    System.out.println();
                }
                break;
            case 8:
//   int mid = 9/2;
                for (int i = 0; i < 9; i++) {
                    for (int j = 0; j < 12; j++) {
                        if (i == 0 || i == middle || i == 8) {
                            System.out.print("*");
                        } else if ((i < middle && j == 11) || (i > middle && j == 11)) {
                            System.out.print("*");
                        } else if ((i < middle && j == 0) || (i > middle && j == 0)) {
                            System.out.print("*");
                        } else {
                            System.out.print(" ");
                        }
                    }
                    System.out.println();
                }
                break;

            case 9:
//                int mid = 9/2;
                for (int i = 0; i < 9; i++) {
                    for (int j = 0; j < 12; j++) {
                        if (i == 0 || i == middle || i == 8) {
                            System.out.print("*");
                        } else if ((i < middle && j == 11) || (i > middle && j == 11)) {
                            System.out.print("*");
                        } else if ((i < middle && j == 0)) {
                            System.out.print("*");
                        } else {
                            System.out.print(" ");
                        }
                    }
                    System.out.println();
                }
                break;


        }
       }
    }
}

//

