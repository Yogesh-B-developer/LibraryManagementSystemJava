package strategy;

import java.util.List;
import java.util.stream.Collectors;

import model.Book;

public class SearchByAuthorStrategy implements BookSearchStrategy{

	@Override
	public List<Book> search(List<Book> books, String authorName) {
		return books.stream()
				.filter(b -> b.getAuthor().equalsIgnoreCase(authorName))
				.collect(Collectors.toList());
	}

}
