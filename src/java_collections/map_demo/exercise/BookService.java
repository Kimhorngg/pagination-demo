package java_collections.map_demo.exercise;
import java.util.*;
import java.util.Collections;
import java.util.List;

public interface BookService {
    void createBook(Book book);
    void updateBookByID(Long id, Book book);
    void deleteBookByID(Long id);
    Collection <Book> getAllBooks();
    boolean checkIfIdExist(Long id);
    Book getBookByID(Long id);
}
