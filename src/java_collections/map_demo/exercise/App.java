package java_collections.map_demo.exercise;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BookService bookService = new BookServiceImpl();

        System.out.println("Enter book title: ");
        String title = scanner.nextLine();
        System.out.println("Enter book description: ");
        String description = scanner.nextLine();

        Book book = new Book(title,description);
        bookService.createBook(book);

        System.out.println(bookService.getAllBooks());

        Book book1 = new Book();
        book1.setId(book.getId());
        book1.setTitle("Real Book");
        book1.setDescription("the best.");
        //update book by id
        bookService.updateBookByID(book.getId(), book1);
        //get by id
        System.out.println(bookService.getBookByID(1L));
        //delete book
        System.out.println("Enter id to delete : ");
        Long id = Long.parseLong(scanner.nextLine());
        if(bookService.checkIfIdExist(id)){
            bookService.deleteBookByID(id);
        }else{
            System.out.println("The book doesn't exist.");
        }
        bookService.deleteBookByID(book1.getId());
        System.out.println(bookService.getAllBooks());
    }

}
