package oopbasic.encapsulation;

public class Student {
    private String name;
    private int age;


    Student(String name, int age){
        this.name = name;
        this.age = age;
    }

    public String getName(){
        return name;
    }
    public int getAge(){
        return age;
    }

    public static void main(String[] args){
        Student student = new Student("edward martin", 17);
        System.out.println(student.name);
        System.out.println(student.age);
    }
}
