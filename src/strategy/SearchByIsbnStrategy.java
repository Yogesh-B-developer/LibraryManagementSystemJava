package strategy;

import java.util.List;
import java.util.stream.Collectors;

import model.Book;

public class SearchByIsbnStrategy implements BookSearchStrategy {
    @Override
    public List<Book> search(List<Book> books, String query) {
        return books.stream()
                .filter(b -> b.getIsbn().equals(query))
                .collect(Collectors.toList());
    }
}
