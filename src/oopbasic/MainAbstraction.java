package oopbasic;

public class MainAbstraction {
    public static void main(String[] args) {
        Animals myDog = new Dogs();
        myDog.makeSound(); // Bark
        myDog.sleep();     // Sleeping...
    }
}
