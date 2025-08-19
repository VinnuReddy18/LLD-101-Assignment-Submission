# Amazon Bestsellers Dataset Analysis

A Java application for analyzing Amazon's top 50 bestselling books dataset (2009-2019) with 550 book records.

## Project Structure

### Core Classes

- **Book.java** - Data model representing a book with attributes: title, author, user rating, reviews, price, year, and genre
- **DataSource.java** - Interface defining the contract for data access, enabling easy switching between data sources
- **CSVDataSource.java** - Implementation of DataSource for reading CSV files
- **BookQueryService.java** - Service class containing all query operations and business logic
- **Driver.java** - Main application class with user interface and menu system



## Features

### Required Tasks
1. **Total books by author** - Count books for a specific author
2. **All authors** - List all unique authors in the dataset
3. **Books by author** - Get all book titles for a specific author
4. **Books by rating** - Find books with a specific user rating
5. **Prices by author** - Get book titles and prices for a specific author

### Additional Features
6. **Search by title** - Find books by partial title match
7. **Books by genre** - Filter books by Fiction/Non Fiction
8. **Books by price range** - Find books within a price range

## Usage

### Compile and Run
```bash
javac *.java
java Driver
```


## Dataset Information

- **Source**: Kaggle - Amazon's Top 50 bestselling books (2009-2019)
- **Records**: 550 books
- **Format**: CSV with 7 columns
- **Columns**: Name, Author, User Rating, Reviews, Price, Year, Genre

### Sample Data
```
Name,Author,User Rating,Reviews,Price,Year,Genre
10-Day Green Smoothie Cleanse,JJ Smith,4.7,17350,8,2016,Non Fiction
1984 (Signet Classics),George Orwell,4.7,21424,6,2017,Fiction
```

## Code Quality Features

- **Error Handling**: Graceful handling of malformed CSV data
- **Input Validation**: Proper parsing of different data types
- **CSV Parsing**: Handles quoted fields with commas
- **Memory Efficient**: Loads data once and reuses for all queries
- **User-Friendly**: Interactive menu system with clear prompts



