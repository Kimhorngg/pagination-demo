package nestedclass;

public class Book {
    int id;
    String title;
    double price;

    class Author{
        String name;
        int age;

        void showBookInfo(){
            System.out.printf("%s is written by %s", title, name);
        }
    }
}
