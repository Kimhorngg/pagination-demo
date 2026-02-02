package oopbasic;

 class Parent {
    void showMessage(String name) {
        System.out.println("Hello " + name);
    }
}
class Child extends Parent {
    @Override
    void showMessage(String name) {
        System.out.println("Welcome " + name);
    }
}

public class MethodOverriding {
}
