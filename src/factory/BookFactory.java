package factory;

import model.Book;

public class BookFactory {

    public static Book createBook(String isbn, String title,
                                  String author, int year, int copies) {
        return new Book(isbn, title, author, year, copies);
    }
}
