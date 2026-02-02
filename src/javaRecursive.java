public class javaRecursive {

//    public static void main(String[] args) {
//        System.out.println(sum(3));
//    }
//    public static int sum(int n) {
//        if (n <= 0) {           // base case
//            return 0;           // ← stops recursion
//        }
//        return n + sum(n - 1);  // recursive case – keeps calling
//    }public class Main {
//
//
//    public static void Arr(int [] array ) {
//        for (int n : array){
//            System.out.println(n);
//        }
//
//    }
//    public static void main(String[] args) {
//        int[] nums = {10, 20, 30};
//        Arr(nums);
//    }
public static int factorial(int n) {
// Base case
    if (n == 0 || n == 1) {
        return 1; //  this return STOPS recursion
    }
// Recursive case
    return n * factorial(n - 1);

}

    public static void main(String[] args) {
        int result = factorial(4);
        System.out.print(result);
    }

//


}
