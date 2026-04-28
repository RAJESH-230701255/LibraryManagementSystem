package library;

import java.util.HashMap;
import java.util.Map;

public class libraryManagement {

    private Map<Integer, Book> books;
    private Map<Integer, Member> members;

    public libraryManagement() {
        books = new HashMap<>();
        members = new HashMap<>();
    }

    // Check if member exists
    public boolean isMemberExists(int memberId) {
        return members.containsKey(memberId);
    }

    // Validate login
    public boolean validateMember(int memberId, String username, String password) {
        if (!members.containsKey(memberId)) {
            System.out.println("Member not found");
            return false;
        }

        Member member = members.get(memberId);
        if (member.getUsername().equals(username) && member.getPassword().equals(password)) {
            return true;
        } else {
            System.out.println("Invalid username or password");
            return false;
        }
    }

    // Add book
    public void addBook(Book book) {
        books.put(book.getBookId(), book);
        System.out.println("Book added successfully");
    }

    // Remove book by ID
    public void removeBook(int bookId) {
        if (books.remove(bookId) != null) {
            System.out.println("Book removed successfully");
        } else {
            System.out.println("Book not found");
        }
    }

    // Register member
    public void registerMember(Member member) {
        members.put(member.getMemberId(), member);
        System.out.println("Member registered successfully");
    }

    // Borrow book
    public void borrowBook(int memberId, int bookId) {

        if (!members.containsKey(memberId)) {
            System.out.println("Member not found");
            return;
        }

        if (!books.containsKey(bookId)) {
            System.out.println("Book not found");
            return;
        }

        Book book = books.get(bookId);
        Member member = members.get(memberId);

        if (book.borrowBook()) {
            member.borrowBook(book);
            System.out.println("Book borrowed successfully");
        } else {
            System.out.println("Book is out of stock");
        }
    }

    // Return book
    public void returnBook(int memberId, int bookId) {

        if (!members.containsKey(memberId)) {
            System.out.println("Member not found");
            return;
        }

        if (!books.containsKey(bookId)) {
            System.out.println("Book not found");
            return;
        }

        Book book = books.get(bookId);
        Member member = members.get(memberId);

        if (member.getBorrowedBooks().contains(book)) {
            book.returnBook();
            member.returnBook(book);
            System.out.println("Book returned successfully");
        } else {
            System.out.println("This member did not borrow this book");
        }
    }

    // View all books
    public void viewAllBooks() {
        System.out.println("\nAll Books:");
        System.out.println("------------------------");

        for (Book book : books.values()) {
            System.out.println(book);
        }

        System.out.println("------------------------");
    }

    // View borrowed books of a member
    public void viewBorrowedBooks(int memberId) {

        if (!members.containsKey(memberId)) {
            System.out.println("Member not found");
            return;
        }

        Member member = members.get(memberId);

        if (member.getBorrowedBooks().isEmpty()) {
            System.out.println("No books borrowed by Member ID: " + memberId);
            return;
        }

        System.out.println("\nBooks Borrowed by Member ID: " + memberId);
        System.out.println("--------------------------------");

        for (Book book : member.getBorrowedBooks()) {
            System.out.println(book);
        }

        System.out.println("--------------------------------");
    }
}