import java.util.List;
import java.util.Set;
import java.util.Scanner;

/**
 * Driver class contains the main method and coordinates the application
 * Uses modular design with separate service classes for better maintainability
 */
public class Driver {
    private static BookQueryService queryService;
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        // Initialize data source (can easily be changed to database or other sources)
        DataSource dataSource = new CSVDataSource("bestsellers with categories.csv");
        
        // Load the dataset
        List<Book> books = dataSource.loadBooks();
        
        if (books.isEmpty()) {
            System.out.println("No books loaded from dataset!");
            return;
        }
        
        // Initialize query service
        queryService = new BookQueryService(books);
        
        System.out.println("Amazon Bestsellers Dataset Analysis");
        System.out.println("===================================");
        System.out.println("Data Source: " + dataSource.getSourceDescription());
        System.out.println("Total books loaded: " + queryService.getTotalBooks());
        System.out.println();
        
        // Display menu and handle user choices
        displayMenu();
    }
    
    /**
     * Display interactive menu for different analysis tasks
     */
    private static void displayMenu() {
        while (true) {
            System.out.println("\nChoose an analysis task:");
            System.out.println("1. Total number of books by an author");
            System.out.println("2. All authors in the dataset");
            System.out.println("3. Names of all books by an author");
            System.out.println("4. Classify books by user rating");
            System.out.println("5. Price of all books by an author");
            System.out.println("6. Search books by title");
            System.out.println("7. Books by genre");
            System.out.println("8. Books by price range");
            System.out.println("9. Display all books");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline
            
            switch (choice) {
                case 1:
                    totalBooksByAuthor();
                    break;
                case 2:
                    allAuthors();
                    break;
                case 3:
                    booksByAuthor();
                    break;
                case 4:
                    classifyByRating();
                    break;
                case 5:
                    pricesByAuthor();
                    break;
                case 6:
                    searchByTitle();
                    break;
                case 7:
                    booksByGenre();
                    break;
                case 8:
                    booksByPriceRange();
                    break;
                case 9:
                    displayAllBooks();
                    break;
                case 0:
                    System.out.println("Goodbye!");
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
    
    /**
     * Task 1: Total number of books by an author
     */
    private static void totalBooksByAuthor() {
        System.out.print("Enter author name: ");
        String authorName = scanner.nextLine();
        
        int count = queryService.getTotalBooksByAuthor(authorName);
        System.out.println("Total books by " + authorName + ": " + count);
    }
    
    /**
     * Task 2: All authors in the dataset
     */
    private static void allAuthors() {
        Set<String> authors = queryService.getAllAuthors();
        
        System.out.println("All authors in the dataset (" + authors.size() + " unique authors):");
        for (String author : authors) {
            System.out.println("- " + author);
        }
    }
    
    /**
     * Task 3: Names of all books by an author
     */
    private static void booksByAuthor() {
        System.out.print("Enter author name: ");
        String authorName = scanner.nextLine();
        
        List<Book> authorBooks = queryService.getBooksByAuthor(authorName);
        
        if (authorBooks.isEmpty()) {
            System.out.println("No books found by " + authorName);
        } else {
            System.out.println("Books by " + authorName + ":");
            for (Book book : authorBooks) {
                System.out.println("- " + book.getTitle());
            }
        }
    }
    
    /**
     * Task 4: Classify books by user rating
     */
    private static void classifyByRating() {
        System.out.print("Enter user rating (e.g., 4.7): ");
        double rating = scanner.nextDouble();
        scanner.nextLine(); // consume newline
        
        List<Book> ratedBooks = queryService.getBooksByRating(rating);
        
        if (ratedBooks.isEmpty()) {
            System.out.println("No books found with rating " + rating);
        } else {
            System.out.println("Books with user rating " + rating + ":");
            for (Book book : ratedBooks) {
                System.out.println("- " + book.getTitle() + " by " + book.getAuthor());
            }
        }
    }
    
    /**
     * Task 5: Price of all books by an author
     */
    private static void pricesByAuthor() {
        System.out.print("Enter author name: ");
        String authorName = scanner.nextLine();
        
        List<Book> authorBooks = queryService.getBooksWithPricesByAuthor(authorName);
        
        if (authorBooks.isEmpty()) {
            System.out.println("No books found by " + authorName);
        } else {
            System.out.println("Books and prices by " + authorName + ":");
            for (Book book : authorBooks) {
                System.out.printf("- %s: $%.2f%n", book.getTitle(), book.getPrice());
            }
        }
    }
    
    /**
     * Search books by title
     */
    private static void searchByTitle() {
        System.out.print("Enter title or partial title: ");
        String titleQuery = scanner.nextLine();
        
        List<Book> matchingBooks = queryService.searchBooksByTitle(titleQuery);
        
        if (matchingBooks.isEmpty()) {
            System.out.println("No books found matching: " + titleQuery);
        } else {
            System.out.println("Books matching '" + titleQuery + "':");
            for (Book book : matchingBooks) {
                System.out.println("- " + book.getTitle() + " by " + book.getAuthor());
            }
        }
    }
    
    /**
     * Get books by genre
     */
    private static void booksByGenre() {
        System.out.print("Enter genre (Fiction/Non Fiction): ");
        String genre = scanner.nextLine();
        
        List<Book> genreBooks = queryService.getBooksByGenre(genre);
        
        if (genreBooks.isEmpty()) {
            System.out.println("No books found in genre: " + genre);
        } else {
            System.out.println("Books in " + genre + " genre (" + genreBooks.size() + " books):");
            for (Book book : genreBooks) {
                System.out.println("- " + book.getTitle() + " by " + book.getAuthor());
            }
        }
    }
    
    /**
     * Get books by price range
     */
    private static void booksByPriceRange() {
        System.out.print("Enter minimum price: $");
        double minPrice = scanner.nextDouble();
        System.out.print("Enter maximum price: $");
        double maxPrice = scanner.nextDouble();
        scanner.nextLine(); // consume newline
        
        List<Book> priceRangeBooks = queryService.getBooksByPriceRange(minPrice, maxPrice);
        
        if (priceRangeBooks.isEmpty()) {
            System.out.println("No books found in price range $" + minPrice + " - $" + maxPrice);
        } else {
            System.out.println("Books in price range $" + minPrice + " - $" + maxPrice + ":");
            for (Book book : priceRangeBooks) {
                System.out.printf("- %s by %s: $%.2f%n", book.getTitle(), book.getAuthor(), book.getPrice());
            }
        }
    }
    
    /**
     * Display all books in the dataset
     */
    private static void displayAllBooks() {
        System.out.println("All books in the dataset:");
        System.out.println("========================");
        
        List<Book> allBooks = queryService.getBooksByGenre("Fiction");
        allBooks.addAll(queryService.getBooksByGenre("Non Fiction"));
        
        for (Book book : allBooks) {
            book.printDetails();
        }
    }
}