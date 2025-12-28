package strategy;

import java.util.List;
import java.util.stream.Collectors;

import model.Book;

public class SearchByTitleStrategy implements BookSearchStrategy {
    @Override
    public List<Book> search(List<Book> books, String query) {
        return books.stream()
                .filter(b -> b.getTitle().equalsIgnoreCase(query))
                .collect(Collectors.toList());
    }
}
