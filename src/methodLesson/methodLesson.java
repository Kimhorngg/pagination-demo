package methodLesson;

public class methodLesson {
    public static int getTheValue(int a){
        return 2+a;
    }

//    Method with no parameter, no return type
    static void sayHello(){
        System.out.println("Hi");
    }
    static void logo(){
        System.out.println("""
                |\\---/|
                | o_o |
                 \\_^_/
                """);
    }
    static void menu(){
        System.out.println("""
                1. Create a Product
                2. Update a Product
                3. Delete a Product
                4. Get all products
                """);
    }

//    Method with no parameter, with return type
    static double getAnotherValue(){
//        Math here is class
        return  Math.random();
    }
    static String getAWelcomeMessage(){
        return "Hello everyone";
    }

//    Method with parameter, no return type
void createProduct(String name, float price, int qty){

}

//    Method with parameter, with return type
//    Check if the number is positive or negative
    static boolean isNumberPositive(int number){
//        if(number> 0){
//            return true;
//        }else{
//            return false;
//        }
//        return number > 0? true: false;
        return number> 0;
    }

    static int maximum (int... num){
        int max=0;
        for(int i = 0; i < num.length; i++){
            if(num[i] > max){
                max =num[i] ;
            }
        }
        return max;
    }
}
