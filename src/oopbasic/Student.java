package oopbasic;

public class Student {

    //state
    int ID;
    String name;
    int age ;
    //behavior


//    constructor
//    default constructor
//    Student(){
//    }
//    no-argument constructor
    Student(){
        name = "N/A";
    }
//    parameter constructor
    Student(String name){
        this.name = name;
    }
    public Student (int id, String name, int age){
        this(name);
        this.ID = id;
        this.name = name;
        this.age = age;
    }
//    methods
    public void printStudentInfo(){
        System.out.println("Student ID: "+this.ID);
        System.out.println("Student Name: "+this.name);
        System.out.println("Student Age: "+this.age);
    }


}
