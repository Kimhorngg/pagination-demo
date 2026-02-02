public class PrintMethod {
    public static void main(String[] args) {
        //print doesn't start a new line but u can start by using \n
        System.out.print("Zhang lurang \n");

        //println start a new line
        System.out.println("Edward Martin Play The Beat");
        System.out.println("""
                 __  __            _   _         ____  _                   _   _         \s
                |  \\/  | __ _ _ __| |_(_)_ __   |  _ \\| | __ _ _   _ ___  | |_| |__   ___\s
                | |\\/| |/ _` | '__| __| | '_ \\  | |_) | |/ _` | | | / __| | __| '_ \\ / _ \\
                | |  | | (_| | |  | |_| | | | | |  __/| | (_| | |_| \\__ \\ | |_| | | |  __/
                |_|__|_|\\__,_|_|  _\\__|_|_| |_| |_|   |_|\\__,_|\\__, |___/  \\__|_| |_|\\___|
                | __ )  ___  __ _| |_                          |___/                     \s
                |  _ \\ / _ \\/ _` | __|                                                   \s
                | |_) |  __/ (_| | |_                                                    \s
                |____/ \\___|\\__,_|\\__|                                                   \s
                """);

        //print format
        String name = "Robert";
        int age = 43;
        float height = 1.87f;
        System.out.printf("""
                Hello My name is %s
                I am %d years old
                and my height is %.2f
                """,name, age, height);

        System.out.printf("My height is %.2f\n", height);
        System.out.printf("Hello my name is %s, and I am %d years old\n", name, age);
        System.out.println("This is a new line");
    }
}

