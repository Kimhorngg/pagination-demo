public class Operators {
    public static void main(String[] args) {
        //Arithmetic Operator
        int a = 5;
        int b = 4;
        int c = a + b;
        int d = a - b;
        int e = a * b;
        int f = a / b;
        int g = a % b;

        System.out.println(c);


        //Relational Operator
        int x = 10;
        int y =5;

        boolean q = x != y;
        boolean w = !(x == y);
        boolean p = (x <= y) || (x>0);
        boolean m = (x >= y) && (y>0);
        boolean u = x < y;
        boolean n = x > y;
        System.out.println(q);
        System.out.println(w);
        System.out.println(p);
        System.out.println(m);
        System.out.println(u);
        System.out.println(n);

        //Unary Operators
        int k = 10;
        int v = 5;
         k++; //11
        k += 4;// 11+4 = 15
        k--;//14
        System.out.println(--k);

        //Bitwise Operators
        int r = 10;
        System.out.println();

    }
}
