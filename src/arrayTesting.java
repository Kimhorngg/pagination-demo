import java.util.Arrays;
import java.util.Scanner;

public class arrayTesting {
    public static void main(String[] args) {
        Scanner scanner= new Scanner(System.in);
//        System.out.print("Enter the length of array: ");
//        int length= scanner.nextInt();
//
//        int [] numArr = new int[length];

//        for( int n : numArr){
//            System.out.println(n);
//        }
//        int sum = 0;
//        int average;
//        for( int i = 0; i < numArr.length;i++){
//            System.out.print("Enter the number of array: ");
//            int element = scanner.nextInt();
//            sum +=element;
//        }
//        System.out.println("Sum: "+sum);
//        System.out.println("Average: "+ sum/ numArr.length);

//        find the maximum
        System.out.print("Enter the size of array: ");
        int size = scanner.nextInt();

        int [] numArr = new int[size];

        for(int i = 0; i < numArr.length ; i++){
            System.out.print("Enter the number of array: ");
            int element = scanner.nextInt();
            numArr[i]=element;

        }
        int maximum = numArr[0];
        for(int i = 1; i< numArr.length; i++){
            if(maximum< numArr[i]){
                maximum=numArr[i];
            }
        }
        System.out.println("maximum: "+maximum);

//        Linear Search
        int [] num = {4,26,2,2,5};
        int target =2 ;
        for(int i = 0; i < num.length; i++){
            if( num[i] == target){
                System.out.println("Target found at index: "+i);
            }
        }

//     Binary Search
        int [] arr = {4, 5, 2, 1, 7, 12, 14};
        for( int i = 0; i< arr.length-1 ;i++){

        }

        for( int a : arr){
            System.out.println(a);
        }
        int targets = 12;
        int lows = 0;
        int high =arr.length - 1;
        while (lows<= high){
            int mid = (lows + high) / 2;
            if (arr[mid] == target) {
                System.out.println("Target found at index " + mid);
                break;
            } else if (arr[mid] < targets) {
                lows = mid + 1;
            } else {
                high = mid - 1;
            }

        }


    }
}
