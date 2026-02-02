public class EncapsulationMain {
    public static void main(String[] args) {
        PinkPanther p = new PinkPanther();
        p.setName("Capybara"); // setter sets the value
        String studentName = p.getName(); //getter reads AND gives
        System.out.println(studentName);   // Output: Capybara
    }
}
