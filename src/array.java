package classwork;

import java.util.Arrays;

public class array {
    public static void main(String[] args) {
        int [] numArr = new int[5];
        numArr[0]=10;
        numArr[1]=12;
        numArr[2]=15;
        numArr[3]=17;
        numArr[4]=13;

//        for loop
        for(int i = 0; i < numArr.length; i++ ){
            System.out.println(numArr[i]+" ");
        }

//        for each loop
        for(int num : numArr){
            System.out.println(num);
        }






//        to access the last element u can also use array.length -1
        System.out.println("Last element "+ numArr[numArr.length-1]);
//        so to display number of the array in here you can use Array.toString(arrname) so it'll display it
        System.out.println(Arrays.toString(numArr));
//        to find the middle of the array you can also use array.length/2
        System.out.println("Last element "+ numArr[numArr.length / 2]);
        String [] strArr = new String [5];
//        double data = 3.14
        double [] data = {3.14,4.5,3.2};
        double firstElement = data[0];
        System.out.println(firstElement);

    }

}
