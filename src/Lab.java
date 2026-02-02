public class Lab {
 //entry point of java program
    //main here is a method
    public static void main(String[] args) {
        // where code runs
        int age = 15;

        //declaration
        int numberOfStudents;
        //assignment
        numberOfStudents = 21;
        //initialization
        int ageOfIstad = 2022;

        //Primitive Data Type
        byte a = 1;
        short b = 2;
        long c = 3;
        int d = 4;
        float e = 5.0f;
        double f = 6.0;
        char letter = 'K';

        //promotion: convert from smaller data type to bigger size of datatype  it only works with primitive type
        byte one = 2; // 1 byte
        short two = a; //2 bytes

        //Casting: convert from bigger size of data type to smaller size of datatype use for primitive type only
        short three = 2;
        byte four = (byte) three;

        //Autoboxing: to make the primitive class to wrapper class
        int number = 18;
        Integer wrappedAge = number;
        //Unboxing: to make wrapper class into primitive class

        Integer l = 19;
        int primeL = l;



    }
}
