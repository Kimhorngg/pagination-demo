 class Student {
    private String names;
    // Setter
    public void setName(String name) {
        this.names = name; // set/update the value
    }
    // Getter
    public String getName() {
        return names;  // read the value AND return it
    }
}

public class MethodOverriding {
    public static void main(String[] args) {
        Student s = new Student();
        s.setName("Capybara"); // setter sets the value
        String studentName = s.getName(); //getter reads AND gives
        System.out.println(studentName);   // Output: Capybara
    }

}
