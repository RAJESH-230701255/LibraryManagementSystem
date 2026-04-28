package library;

import java.util.Scanner;

public class main {

    public static boolean isValidPassword(String password){
        if (password.length() < 8) {
            System.out.println("Password must be at least 8 characters long.");
            return false;
        }

        if (!password.matches(".*[A-Z].*")) {
            System.out.println("Password must contain at least one uppercase letter.");
            return false;
        }

        if (!password.matches(".*[a-z].*")) {
            System.out.println("Password must contain at least one lowercase letter.");
            return false;
        }

        if (!password.matches(".*\\d.*")) {
            System.out.println("Password must contain at least one digit.");
            return false;
        }

        return true;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        libraryManagement lm = new libraryManagement();

        while (true) {

            System.out.println("\n===== LIBRARY MENU =====");
            System.out.println("1. Add Book");
            System.out.println("2. Remove Book");
            System.out.println("3. Register Member");
            System.out.println("4. Borrow Book");
            System.out.println("5. Return Book");
            System.out.println("6. View All Books");
            System.out.println("7. View Borrowed Books");
            System.out.println("8. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    sc.nextLine();
                    System.out.print("Enter Book Title: ");
                    String title = sc.nextLine();

                    System.out.print("Enter Author: ");
                    String author = sc.nextLine();

                    System.out.print("Enter Genre: ");
                    String genre = sc.nextLine();

                    System.out.print("Enter Quantity: ");
                    int quantity = sc.nextInt();

                    lm.addBook(new Book(title, author, genre, quantity));
                    break;

                case 2:
                    System.out.print("Enter Book ID to remove: ");
                    int removeId = sc.nextInt();
                    lm.removeBook(removeId);
                    break;

                case 3:
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Username: ");
                    String username = sc.nextLine();

                    System.out.print("Enter Password: ");
                    String password = sc.nextLine();

                    while (!isValidPassword(password)) {
                        System.out.print("Enter New Password: ");
                        password = sc.nextLine();
                    }

                    lm.registerMember(new Member(name, username, password));
                    break;

                case 4:
                    System.out.print("Enter Member ID: ");
                    int memberId = sc.nextInt();
                    sc.nextLine();

                    if (!lm.isMemberExists(memberId)) {
                        System.out.println("Member does not exist");
                        break;
                    }

                    System.out.print("Enter Username: ");
                    String user = sc.nextLine();

                    System.out.print("Enter Password: ");
                    String pass = sc.nextLine();

                    if (!lm.validateMember(memberId, user, pass)) {
                        break;
                    }

                    System.out.print("Enter Book ID: ");
                    int bookId = sc.nextInt();

                    lm.borrowBook(memberId, bookId);
                    break;

                case 5:
                    System.out.print("Enter Member ID: ");
                    int memId = sc.nextInt();
                    sc.nextLine();

                    if (!lm.isMemberExists(memId)) {
                        System.out.println("Member does not exist");
                        break;
                    }

                    System.out.print("Enter Username: ");
                    String u = sc.nextLine();

                    System.out.print("Enter Password: ");
                    String p = sc.nextLine();

                    if (!lm.validateMember(memId, u, p)) {
                        break;
                    }

                    System.out.print("Enter Book ID: ");
                    int bId = sc.nextInt();

                    lm.returnBook(memId, bId);
                    break;

                case 6:
                    lm.viewAllBooks();
                    break;

                case 7:
                    System.out.print("Enter Member ID: ");
                    int mId = sc.nextInt();
                    lm.viewBorrowedBooks(mId);
                    break;

                case 8:
                    System.out.println("Exiting...");
                    sc.close();
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}