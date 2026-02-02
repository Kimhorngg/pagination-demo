package java_collections.map_demo.exercise;

import java.util.*;

public class BookServiceImpl implements BookService{

    Map<Long, Book> bookMap = new HashMap<>();

    @Override
    public void createBook(Book book) {
        bookMap.put(book.getId(),book);
    }

    @Override
    public void updateBookByID(Long id, Book book) {
       bookMap.replace(id,book);
    }

    @Override
    public void deleteBookByID(Long id) {
        bookMap.remove(id);
    }

    @Override
    public Collection<Book> getAllBooks() {
        return bookMap.values();
    }

    @Override
    public boolean checkIfIdExist(Long id) {
        return bookMap.containsKey(id);
    }

    @Override
    public Book getBookByID(Long id) {
       return  bookMap.get(id);
    }
}
