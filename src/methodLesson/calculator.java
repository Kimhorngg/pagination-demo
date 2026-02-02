package methodLesson;

 public class calculator {

     static int sum ( int a, int b){
      return a + b;
    }
    static int minus (int a, int b){
        return a - b ;
    }
    static int multiply (int a, int b){
        return a*b;
    }
    static double divide (int a , int b){
       if(b == 0){
           return 0;

       }else{
           return (double) a / b;
       }
    }
    static void logo(){
        System.out.print("                 _ _.-'`-._ _\n" +
                "                ;.'________'.;\n" +
                "     _________n.[____________].n_________\n" +
                "    |\"\"_\"\"_\"\"_\"\"||==||==||==||\"\"_\"\"_\"\"_\"\"]\n" +
                "    |\"\"\"\"\"\"\"\"\"\"\"||..||..||..||\"\"\"\"\"\"\"\"\"\"\"|\n" +
                "    |LI LI LI LI||LI||LI||LI||LI LI LI LI|\n" +
                "    |.. .. .. ..||..||..||..||.. .. .. ..|\n" +
                "    |LI LI LI LI||LI||LI||LI||LI LI LI LI|\n" +
                " ,,;;,;;;,;;;,;;;,;;;,;;;,;;;,;;,;;;,;;;,;;,,\n" +
                ";;jgs;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;");
    }

    public static void main(String[] args){
        logo();
         double value = Math.pow(4,3);
         System.out.println(value);
        System.out.println("Result of pow: "+ pow(4,3));
        System.out.println("Result of add: "+sum(4,3));
        System.out.println("Result of minus: "+minus(4,3));
        System.out.println("Result of multiply: "+multiply(4,3));
        System.out.println("Result of divide: "+divide(4,4));
    }

    public static int pow (int x, int y){
         int result = 1;
        for(int i= 0 ; i < y; i++){
            result *= x;
        }
        return result;
    }





}
