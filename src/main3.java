class student{
    String name;
    int age;
    int id;

    public void setName(String name){
        this.name = name;
    }

    public String getName(){
        return name;
    }
}

class teacher extends student {
    float salary;

    public void setSalary(float salary) {
        this.salary = salary;
    }
    public float getSalary(){
        return salary;
    }
}


public class main3 {
    public static void main(String[] args) {
        teacher obj = new teacher();
        obj.setName("KunThea");
        System.out.println(obj.getName());
    }
}
