package library;

import java.util.ArrayList;

public class Member {

    private static int nextId = 1;   // Auto-generate member IDs

    private int memberId;
    private String name;
    private String username;
    private String password;
    private ArrayList<Book> borrowedBooks;

    // Constructor
    public Member(String name, String username, String password) {
        this.memberId = nextId++;
        this.name = name;
        this.username = username;
        this.password = password;
        this.borrowedBooks = new ArrayList<>();
    }

    // Getters
    public int getMemberId() {
        return memberId;
    }

    public String getName() {
        return name;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public ArrayList<Book> getBorrowedBooks() {
        return borrowedBooks;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    // Borrow / Return operations
    public void borrowBook(Book book) {
        borrowedBooks.add(book);
    }

    public void returnBook(Book book) {
        borrowedBooks.remove(book);
    }

    // Display
    @Override
    public String toString() {
        return "Member ID   : " + memberId + "\n" +
               "Name        : " + name + "\n" +
               "Username    : " + username + "\n";
    }
}