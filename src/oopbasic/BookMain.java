package oopbasic;

public class BookMain {
    public static void main(String[] args) {
        Book book = new Book (1, "The obstacle is a way","Ryan Holiday");
        System.out.println("Book title: "+book.title);
        Book book2 = new Book(2, "A brief history of time", "Stephen Hawking", 22.00);
        System.out.println(book2);
    }
}
