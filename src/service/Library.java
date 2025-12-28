package service;

import model.Book;
import model.Patron;
import strategy.BookSearchStrategy;

import java.util.*;

public class Library {

    private final Map<String, Book> books = new HashMap<>();
    private final Map<String, Patron> patrons = new HashMap<>();

    public void addBook(Book book) {
        books.put(book.getIsbn(), book);
    }

    public boolean bookExists(String isbn) {
        return books.containsKey(isbn);
    }

    public Book getBook(String isbn) {
        return books.get(isbn);
    }

    public void addPatron(Patron patron) {
        patrons.put(patron.getPatronId(), patron);
    }

    public Patron getPatron(String id) {
        return patrons.get(id);
    }

    public List<Book> search(BookSearchStrategy strategy, String query) {
        return strategy.search(new ArrayList<>(books.values()), query);
    }
}
