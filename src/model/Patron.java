package model;

import java.util.ArrayList;
import java.util.List;

public class Patron {
    private final String patronId;
    private String name;
    private final List<Book> borrowingHistory = new ArrayList<>();

    public Patron(String patronId, String name) {
        this.patronId = patronId;
        this.name = name;
    }

    public String getPatronId() { return patronId; }
    public List<Book> getBorrowingHistory() { return borrowingHistory; }

    public void addToHistory(Book book) {
        borrowingHistory.add(book);
    }
}
