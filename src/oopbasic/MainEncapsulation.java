package oopbasic;


public class MainEncapsulation {


    public static void main(String[] args) {
        Encapsulation s = new Encapsulation();
        s.setNames("Capybara"); // setter sets the value
        String studentName = s.getNames(); //getter reads AND gives
        System.out.println(studentName);   // Output: Capybara

    }



}



