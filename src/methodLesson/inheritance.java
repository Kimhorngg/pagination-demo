package methodLesson;
//
//class Animal {
//    void eat() {
//        System.out.println("Animal eats food");
//    }
//}
//class Dog extends Animal {
//    void bark() {
//        System.out.println("Dog barks");
//    }
////}
//class Parent {
//    void showMessage(String name) {
//        System.out.println("Hello " + name);
//    }
//}
//class Child extends Parent {
//    @Override
//    void showMessage(String name) {
//        System.out.println("Welcome " + name);
//    }
//}
//public class inheritance {
//    public static void main(String[] args) {
//        Child test = new Child();
//        test.showMessage("home");
//
//    }
//}
abstract class Animal {
    abstract void sound();
    void sleep() {
        System.out.println("Animal is sleeping");
    }
}
class Dog extends Animal {
    void sound() {
        System.out.println("Dog barks");
    }
}
public class inheritance {
    public static void main(String[] args) {
        Animal dog = new Dog();
        dog.sound();
        dog.sleep();
    }
}




//}
