import java.util.List;
import java.util.Set;
import java.util.HashSet;
import java.util.ArrayList;

/**
 * BookQueryService handles all query operations on the book dataset
 * This separates the query logic from the main driver, making it more modular
 */
public class BookQueryService {
    private List<Book> books;
    
    public BookQueryService(List<Book> books) {
        this.books = books;
    }
    
    /**
     * Get total number of books by a specific author
     * @param authorName the author to search for
     * @return count of books by the author
     */
    public int getTotalBooksByAuthor(String authorName) {
        int count = 0;
        for (Book book : books) {
            if (book.getAuthor().equalsIgnoreCase(authorName)) {
                count++;
            }
        }
        return count;
    }
    
    /**
     * Get all unique authors in the dataset
     * @return Set of all author names
     */
    public Set<String> getAllAuthors() {
        Set<String> authors = new HashSet<>();
        for (Book book : books) {
            authors.add(book.getAuthor());
        }
        return authors;
    }
    
    /**
     * Get all books by a specific author
     * @param authorName the author to search for
     * @return List of books by the author
     */
    public List<Book> getBooksByAuthor(String authorName) {
        List<Book> authorBooks = new ArrayList<>();
        for (Book book : books) {
            if (book.getAuthor().equalsIgnoreCase(authorName)) {
                authorBooks.add(book);
            }
        }
        return authorBooks;
    }
    
    /**
     * Get all books with a specific user rating
     * @param rating the rating to search for
     * @return List of books with the specified rating
     */
    public List<Book> getBooksByRating(double rating) {
        List<Book> ratedBooks = new ArrayList<>();
        for (Book book : books) {
            if (Math.abs(book.getUserRating() - rating) < 0.01) {
                ratedBooks.add(book);
            }
        }
        return ratedBooks;
    }
    
    /**
     * Get books by author with their prices
     * @param authorName the author to search for
     * @return List of books by the author (includes price info)
     */
    public List<Book> getBooksWithPricesByAuthor(String authorName) {
        return getBooksByAuthor(authorName); // Same as getBooksByAuthor since Book contains price
    }
    
    /**
     * Search books by title (partial match)
     * @param titleQuery the title or partial title to search for
     * @return List of books matching the title query
     */
    public List<Book> searchBooksByTitle(String titleQuery) {
        List<Book> matchingBooks = new ArrayList<>();
        for (Book book : books) {
            if (book.getTitle().toLowerCase().contains(titleQuery.toLowerCase())) {
                matchingBooks.add(book);
            }
        }
        return matchingBooks;
    }
    
    /**
     * Get books by genre
     * @param genre the genre to filter by
     * @return List of books in the specified genre
     */
    public List<Book> getBooksByGenre(String genre) {
        List<Book> genreBooks = new ArrayList<>();
        for (Book book : books) {
            if (book.getGenre().equalsIgnoreCase(genre)) {
                genreBooks.add(book);
            }
        }
        return genreBooks;
    }
    
    /**
     * Get books within a price range
     * @param minPrice minimum price
     * @param maxPrice maximum price
     * @return List of books within the price range
     */
    public List<Book> getBooksByPriceRange(double minPrice, double maxPrice) {
        List<Book> priceRangeBooks = new ArrayList<>();
        for (Book book : books) {
            if (book.getPrice() >= minPrice && book.getPrice() <= maxPrice) {
                priceRangeBooks.add(book);
            }
        }
        return priceRangeBooks;
    }
    
    /**
     * Get total number of books in the dataset
     * @return total count of books
     */
    public int getTotalBooks() {
        return books.size();
    }
}