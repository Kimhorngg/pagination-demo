package oopbasic;

abstract class Animals {
    abstract void makeSound(); // abstract method
    void sleep() { // concrete method
        System.out.println("Sleeping...");
    }
}
class Dogs extends Animals {
    void makeSound() {
        System.out.println("Bark");
    }
}
