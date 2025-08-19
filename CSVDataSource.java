import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * CSVDataSource implements DataSource for CSV file reading
 * This implementation can be easily replaced with other data sources
 */
public class CSVDataSource implements DataSource {
    private String filename;
    
    public CSVDataSource(String filename) {
        this.filename = filename;
    }
    
    @Override
    public List<Book> loadBooks() {
        List<Book> books = new ArrayList<>();
        
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            boolean isFirstLine = true;
            
            while ((line = br.readLine()) != null) {
                // Skip header line
                if (isFirstLine) {
                    isFirstLine = false;
                    continue;
                }
                
                try {
                    Book book = parseLine(line);
                    if (book != null) {
                        books.add(book);
                    }
                } catch (Exception e) {
                    System.err.println("Error parsing line: " + line);
                    System.err.println("Error: " + e.getMessage());
                }
            }
            
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        }
        
        return books;
    }
    
    @Override
    public String getSourceDescription() {
        return "CSV File: " + filename;
    }
    
    /**
     * Parses a single line from CSV and creates a Book object
     * @param line CSV line to parse
     * @return Book object or null if parsing fails
     */
    private Book parseLine(String line) {
        try {
            // Handle CSV parsing with potential commas in quoted fields
            List<String> fields = parseCSVLine(line);
            
            if (fields.size() != 7) {
                System.err.println("Invalid number of fields in line: " + line);
                return null;
            }
            
            String title = fields.get(0).trim();
            String author = fields.get(1).trim();
            double userRating = Double.parseDouble(fields.get(2).trim());
            int reviews = Integer.parseInt(fields.get(3).trim());
            double price = Double.parseDouble(fields.get(4).trim());
            int year = Integer.parseInt(fields.get(5).trim());
            String genre = fields.get(6).trim();
            
            return new Book(title, author, userRating, reviews, price, year, genre);
            
        } catch (NumberFormatException e) {
            System.err.println("Number format error in line: " + line);
            return null;
        }
    }
    
    /**
     * Parses a CSV line handling quoted fields that may contain commas
     * @param line the CSV line to parse
     * @return List of field values
     */
    private List<String> parseCSVLine(String line) {
        List<String> fields = new ArrayList<>();
        boolean inQuotes = false;
        StringBuilder currentField = new StringBuilder();
        
        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);
            
            if (c == '"') {
                inQuotes = !inQuotes;
            } else if (c == ',' && !inQuotes) {
                fields.add(currentField.toString());
                currentField = new StringBuilder();
            } else {
                currentField.append(c);
            }
        }
        
        // Add the last field
        fields.add(currentField.toString());
        
        return fields;
    }
}