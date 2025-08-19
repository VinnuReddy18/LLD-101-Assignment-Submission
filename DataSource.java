import java.util.List;

/**
 * DataSource interface defines the contract for data access
 * This allows for easy switching between different data sources (file, database, etc.)
 * without changing the core functionality
 */
public interface DataSource {
    /**
     * Load books from the data source
     * @return List of Book objects
     */
    List<Book> loadBooks();
    
    /**
     * Get the source description (e.g., filename, database connection string)
     * @return String describing the data source
     */
    String getSourceDescription();
}