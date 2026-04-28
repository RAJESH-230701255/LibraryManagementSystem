package library;

public class Book {

    private static int nextId = 1;   // Auto-generate book IDs

    private int bookId;
    private String title;
    private String author;
    private String genre;
    private int quantity;

    // Constructor with auto ID
    public Book(String title, String author, String genre, int quantity) {
        this.bookId = nextId++;
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.quantity = quantity;
    }

    // Check availability based on quantity
    public boolean isAvailable() {
        return quantity > 0;
    }

    // Borrow book
    public boolean borrowBook() {
        if (quantity > 0) {
            quantity--;
            return true;
        }
        return false;
    }

    // Return book
    public void returnBook() {
        quantity++;
    }

    // Getters and Setters
    public int getBookId() {
        return bookId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    // Display
    @Override
    public String toString() {
        return "Book ID      : " + bookId + "\n" +
               "Title        : " + title + "\n" +
               "Author       : " + author + "\n" +
               "Genre        : " + genre + "\n" +
               "Available    : " + quantity + "\n";
    }
}