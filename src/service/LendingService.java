package service;



import model.Book;
import model.Patron;
import observer.LibraryObserver;

import java.util.ArrayList;
import java.util.List;

public class LendingService {

    private final List<LibraryObserver> observers = new ArrayList<>();

    public void addObserver(LibraryObserver observer) {
        observers.add(observer);
    }

    private void notifyObservers(String message) {
        observers.forEach(o -> o.update(message));
    }

    public void checkoutBook(Book book, Patron patron) {

        if (book == null) {
            throw new IllegalArgumentException("Book does not exist");
        }

        if (!book.isAvailable()) {
            throw new IllegalStateException("No copies available for this book");
        }

        // Decrease available copies
        book.borrowCopy();
        patron.addToHistory(book);

        // ✅ PRINT AVAILABLE COPIES
        System.out.println(
            "Book borrowed successfully. Available copies: " +
            book.getAvailableCopies() +
            " / " +
            book.getTotalCopies()
        );

        notifyObservers(
            "Checked out: " + book.getTitle() +
            " | Remaining copies: " + book.getAvailableCopies()
        );
    }

    public void returnBook(Book book) {

        if (book == null) {
            throw new IllegalArgumentException("Book does not exist");
        }

        book.returnCopy();

        System.out.println(
            "Book returned successfully. Available copies: " +
            book.getAvailableCopies() +
            " / " +
            book.getTotalCopies()
        );

        notifyObservers(
            "Returned: " + book.getTitle() +
            " | Available copies: " + book.getAvailableCopies()
        );
    }
}

