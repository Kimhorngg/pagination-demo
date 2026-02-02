package exceptions;

import java.util.Scanner;

public class TryWithResourceDemo {
    public static void main(String[] args) {
       try(Scanner scanner = new Scanner(System.in)){
           int age = Integer.parseInt(scanner.nextLine());
           System.out.println("Username: "+ age);
       }catch(NumberFormatException e){
           System.out.println("Error: "+e.getMessage());
       }

    }
}
