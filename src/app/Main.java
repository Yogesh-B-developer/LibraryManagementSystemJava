package app;





import java.util.List;
import java.util.Scanner;

import factory.BookFactory;
import model.Book;
import model.Patron;
import observer.LibraryLogger;
import service.LendingService;
import service.Library;
import strategy.BookSearchStrategy;
import strategy.SearchByAuthorStrategy;
import strategy.SearchByIsbnStrategy;
import strategy.SearchByTitleStrategy;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        Library library = new Library();
        LendingService lendingService = new LendingService();
        lendingService.addObserver(new LibraryLogger());

        boolean running = true;

        while (running) {
            printMenu();
            int choice = readInt();

            switch (choice) {
                case 1 -> addBook(library);
                case 2 -> addPatron(library);
                case 3 -> searchBooks(library);
                case 4 -> checkoutBook(library, lendingService);
                case 5 -> returnBook(library, lendingService);
                case 6 -> checkAvailableCopies(library);

                case 0 -> {
                    running = false;
                    System.out.println("Exiting Library Management System...");
                }
                default -> System.out.println("Invalid choice. Try again.");
            }
        }
    }

    

	private static void printMenu() {
        System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM =====");
        System.out.println("1. Add Book");
        System.out.println("2. Add Patron");
        System.out.println("3. Search Books");
        System.out.println("4. Checkout Book");
        System.out.println("5. Return Book");
        System.out.println("6. Check Available Copies by ISBN");
        System.out.println("0. Exit");
        System.out.print("Enter choice: ");
        

    }

    private static void addBook(Library library) {

        String isbn;
        while (true) {
            System.out.print("ISBN: ");
            isbn = scanner.nextLine();
            if (!library.bookExists(isbn)) break;
            System.out.println("ISBN already exists.");
        }

        System.out.print("Title: ");
        String title = scanner.nextLine();

        System.out.print("Author: ");
        String author = scanner.nextLine();

        System.out.print("Publication Year: ");
        int year = readInt();

        System.out.print("Number of copies: ");
        int copies = readInt();

        Book book = BookFactory.createBook(isbn, title, author, year, copies);
        library.addBook(book);

        System.out.println("Book added with " + copies + " copies.");
    }


    private static void addPatron(Library library) {
        System.out.print("Patron ID: ");
        String id = scanner.nextLine();

        System.out.print("Name: ");
        String name = scanner.nextLine();

        library.addPatron(new Patron(id, name));
        System.out.println("Patron added successfully.");
    }

    private static void searchBooks(Library library) {
        System.out.println("Search by:");
        System.out.println("1. Title");
        System.out.println("2. Author");
        System.out.println("3. ISBN");
        System.out.print("Choice: ");
        int option = readInt();

        System.out.print("Enter search value: ");
        String query = scanner.nextLine();

        BookSearchStrategy strategy = switch (option) {
            case 1 -> new SearchByTitleStrategy();
            case 2 -> new SearchByAuthorStrategy();
            case 3 -> new SearchByIsbnStrategy();
            default -> null;
        };

        if (strategy == null) {
            System.out.println("Invalid search option.");
            return;
        }

        List<Book> results = library.search(strategy, query);

        if (results.isEmpty()) {
            System.out.println("No books found.");
        } else {
            results.forEach(b ->
                    System.out.println(b.getTitle() + " | " + b.getAuthor() +
                            " | Available: " + b.isAvailable()));
        }
    }

    private static void checkoutBook(Library library, LendingService lendingService) {
        System.out.print("ISBN: ");
        String isbn = scanner.nextLine();

        System.out.print("Patron ID: ");
        String patronId = scanner.nextLine();

        Book book = library.getBook(isbn);
        Patron patron = library.getPatron(patronId);

        lendingService.checkoutBook(book, patron);
        System.out.println("Book checked out successfully.");
    }

    private static void returnBook(Library library, LendingService lendingService) {
        System.out.print("ISBN: ");
        String isbn = scanner.nextLine();

        Book book = library.getBook(isbn);
        lendingService.returnBook(book);

        System.out.println("Book returned successfully.");
    }

    private static int readInt() {
        while (!scanner.hasNextInt()) {
            scanner.nextLine();
            System.out.print("Enter a valid number: ");
        }
        int value = scanner.nextInt();
        scanner.nextLine(); // consume newline
        return value;
    }
    private static void checkAvailableCopies(Library library) {
        System.out.print("Enter ISBN: ");
        String isbn = scanner.nextLine();

        Book book = library.getBook(isbn);

        if (book == null) {
            System.out.println("Book not found.");
            return;
        }

        System.out.println(
            "Available Copies: " +
            book.getAvailableCopies() +
            " / " +
            book.getTotalCopies()
        );
    }

    
}

