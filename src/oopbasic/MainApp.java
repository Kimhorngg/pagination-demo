package oopbasic;

public class MainApp {
    public static void main(String[] args) {
        Student student = new Student();

        student.ID= 1;
        student.name =" Edward Martin";
        student.age = 17;
        student.printStudentInfo();
        System.out.println("----------------------------------\n");


        Student student2 = new Student();
        student2.ID= 2;
        student2.name =" Zhang Lurang";
        student2.age = 25;
        student2.printStudentInfo();
        System.out.println("----------------------------------\n");


        Student student3 = new Student();
        System.out.println("Student name by no value constructor: "+ student3.name);
        student3.name ="Su zaizai";
        System.out.println("Student name when u give value constructor: "+ student3.name);
        System.out.println("----------------------------------\n");


        Student student4 = new Student("Sangyan");
        System.out.println("Student name when u give argument constructor: "+ student4.name);

        System.out.println("----------------------------------\n");
        Student student5 = new Student(5, "IU", 18);

        student5.printStudentInfo();

        Student student6 =new Student();
    }
}
