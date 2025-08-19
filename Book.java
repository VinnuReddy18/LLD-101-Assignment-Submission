/**
 * Book class represents a book with its attributes from the Amazon bestsellers dataset
 */
public class Book {
    private String title;
    private String author;
    private double userRating;
    private int reviews;
    private double price;
    private int year;
    private String genre;
    
    /**
     * Constructor to initialize a Book object
     */
    public Book(String title, String author, double userRating, int reviews, double price, int year, String genre) {
        this.title = title;
        this.author = author;
        this.userRating = userRating;
        this.reviews = reviews;
        this.price = price;
        this.year = year;
        this.genre = genre;
    }
    
    // Getters
    public String getTitle() {
        return title;
    }
    
    public String getAuthor() {
        return author;
    }
    
    public double getUserRating() {
        return userRating;
    }
    
    public int getReviews() {
        return reviews;
    }
    
    public double getPrice() {
        return price;
    }
    
    public int getYear() {
        return year;
    }
    
    public String getGenre() {
        return genre;
    }
    
    /**
     * Print formatted details of the book
     */
    public void printDetails() {
        System.out.printf("Title: %s%n", title);
        System.out.printf("Author: %s%n", author);
        System.out.printf("User Rating: %.1f%n", userRating);
        System.out.printf("Reviews: %d%n", reviews);
        System.out.printf("Price: $%.2f%n", price);
        System.out.printf("Year: %d%n", year);
        System.out.printf("Genre: %s%n", genre);
        System.out.println("------------------------");
    }
}