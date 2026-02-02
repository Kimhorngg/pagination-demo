package methodLesson;

public class classObject {
     static class Car {  // Class
        String model;  // Attribute
        void drive() {  // Method
            System.out.println("Driving " + model);
        }
    }


        public static void main(String[] args) {
            Car myCar = new Car();  // Object creation
            myCar.model = "Tesla";
            myCar.drive();  // Outputs: Driving Tesla
        }

}
