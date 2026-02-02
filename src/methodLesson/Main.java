package methodLesson;

public class Main {
    public static void main(String[] args) {
        int get = methodLesson.getTheValue(6);
        System.out.println(get);
        methodLesson.sayHello();
        methodLesson.logo();
        methodLesson.menu();
        methodLesson.getAnotherValue();
        String message = methodLesson.getAWelcomeMessage();
        System.out.println(message);

        System.out.println( methodLesson.isNumberPositive(10));
        System.out.println( methodLesson.isNumberPositive(-2));

        methodLesson.maximum(10,20,30,40,50);
        int maximum =methodLesson.maximum(10,20,30,40,50);
        System.out.println(maximum);
    }
}
