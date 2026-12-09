package se.yrgo.ui;

import java.util.*;
import se.yrgo.database.Database;
import se.yrgo.model.Book;
import se.yrgo.model.LoanStatus;
import se.yrgo.model.User;
import se.yrgo.service.Library;

/** Runs the console-based library application and handles its user interactions. */
public class Main {
    /** Starts the library application, logs in a user, and runs the main menu. */
    static void main() {

        Scanner scanner = new Scanner(System.in);
        Library library = new Library("My Library");

        library.addNewBook(new Book("Introduction to Java Programming", "Y. Liang", "9781292469966", 1));
        library.addNewBook(new Book("Introduction to Java Programming", "Y. Liang", "9781292469966", 2));
        library.addNewBook(new Book("The C++ Programming Language", "B. Stroustrup", "9780321563842", 1));
        library.addNewBook(new Book("The C++ Programming Language", "B. Stroustrup", "9780321563842", 2));
        library.addNewBook(new Book("Spring Boot: Up and Running", "M. Heckler", "9781492076988", 1));
        library.addNewBook(new Book("Linux Bible", "C. Negus", "3556569897897", 1));

        Database database = new Database();
        database.loadDatabaseFromJson("database.json");
        System.out.println("Welcome to the library system!");

        final User loggedInUser = logIn(scanner, database);

        // ---- Menu (loggedInUser is set from here on) ----
        while (true) { // Provide the user the main menu until the user quits.
            System.out.println(
                    "What do you want to do? \n" +
                            "1: Remove Your Account \n" +
                            "2: Borrow Book \n" +
                            "3: Return Book \n" +
                            "4: Show My Books \n" +
                            "5: Show User Info \n" +
                            "6: Add New Book \n" +
                            "7: Remove Book \n" +
                            "8: QUIT");

            if (scanner.hasNextInt()) {
                int choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice) {
                    case 1: // Remove account
                        removeAccount(database, loggedInUser);
                        break;
                    case 2: // Borrow a book
                        library.getBookList().sort(Comparator.naturalOrder());
                        System.out.println("Available books:");
                        for (Book book : library.getBookByStatus(LoanStatus.AVAILABLE)) {
                            System.out.println(book);
                        }
                        System.out.println();
                        System.out.println("Enter the title of the book you want to borrow:");
                        String title = scanner.nextLine();
                        Book bookToBorrow = null;

                        for (Book book : library.getBookByStatus(LoanStatus.AVAILABLE)) {
                            if (book.getTitle().equalsIgnoreCase(title)) {
                                bookToBorrow = book;
                                loggedInUser.addBorrowedBook(bookToBorrow);
                                bookToBorrow.setLoanStatus(LoanStatus.BORROWED);
                                System.out.println("You have borrowed: " + bookToBorrow);
                                break;
                            }
                        }
                        if (bookToBorrow == null) {
                            System.out.println("Book not found or not available.");
                        }
                        break;
                    case 3: // Return a book
                        List<Book> usersBorrowedBooks = loggedInUser.getBorrowedBooks();
                        if (usersBorrowedBooks.isEmpty()) {
                            System.out.println("You have no borrowed books to return.");
                        } else {
                            System.out.println("Your borrowed books:");
                            for (Book book : usersBorrowedBooks) {
                                System.out.println(book);
                            }
                            System.out.println("Enter the title of the book you want to return:");
                            String returnTitle = scanner.nextLine();
                            Book bookToReturn = null;
                            if (usersBorrowedBooks.isEmpty()) {
                                System.out.println("You have no borrowed books to return.");
                            } else {
                                for (Book book : usersBorrowedBooks) {
                                    if (book.getTitle().equalsIgnoreCase(returnTitle)) {
                                        bookToReturn = book;
                                        loggedInUser.removeBorrowedBook(bookToReturn);
                                        bookToReturn.setLoanStatus(LoanStatus.AVAILABLE);
                                        System.out.println("You have returned: " + bookToReturn);
                                        break;
                                    }
                                }
                                if (bookToReturn == null) {
                                    System.out.println("Book not found in your borrowed list.");
                                }
                            }
                        }
                        break;
                    case 4: // Show my borrowed books
                        List<Book> borrowedBooks = loggedInUser.getBorrowedBooks();
                        if (borrowedBooks.isEmpty()) {
                            System.out.println("You have no borrowed books.");
                        } else {
                            System.out.println("Your borrowed books:");
                            for (Book book : borrowedBooks) {
                                System.out.println(book);
                            }
                        }
                        break;
                    case 5: // Show Userinfo
                        showUserInfo(loggedInUser);
                        break;

                    case 6: // Add New Book
                        addNewBookToLibrary(scanner, library);
                        break;

                    case 7: // Remove Book
                        removeBookFromLibrary(scanner, library);
                        break;

                    case 8: // Quit
                        System.out.println("Exiting the program. Goodbye!");
                        System.exit(0);
                    default:
                        System.out.println("Invalid choice. Please try again.");
                }
            } else {
                System.out.println("Invalid input. Please enter a number.");
                scanner.nextLine();
            }
        }
    }

    /**
     * Prompts for a title and removes the matching available book copy.
     *
     * @param scanner reads the title entered by the user
     * @param library library from which to remove the book
     */
    private static void removeBookFromLibrary(Scanner scanner, Library library) {
        System.out.println("Books currently available:");
        for (Book book : library.getBookByStatus(LoanStatus.AVAILABLE)) {
            System.out.println(book);
        }
        System.out.println("Enter title of book to remove.");
        String title = scanner.nextLine();
        Book bookToRemove = null;

        for (Book book : library.getBookByStatus(LoanStatus.AVAILABLE)) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                bookToRemove = book;
                library.removeBook(bookToRemove);
                break;
            }
        }
        if (bookToRemove == null) {
            System.out.println("Book not found or not available.");
        }
    }

    /**
     * Prompts for book details, assigns the next copy number for its ISBN, and
     * adds the book to the library.
     *
     * @param scanner reads the book details entered by the user
     * @param library library to which the book is added
     */
    private static void addNewBookToLibrary(Scanner scanner, Library library) {
        System.out.println("Enter Book Details.");
        System.out.printf("Title: ");
        String title = scanner.nextLine();
        System.out.printf("Author: ");
        String author = scanner.nextLine();
        System.out.printf("ISBN: ");
        String isbn = scanner.nextLine();

        int copyNo = library.getBookList().stream()
                .filter(book -> book.getIsbn().equals(isbn))
                .mapToInt(Book::getCopyNo)
                .max()
                .orElse(0) + 1;
        try {
            library.addNewBook(new Book(title, author, isbn, copyNo));
        } catch (IllegalArgumentException e) {
            System.out.println("Failed to add book to library. " + e.getMessage());
        }

    }

    /**
     * Repeatedly prompts the user to log in or create an account.
     *
     * @param scanner reads the user's choice and account credentials
     * @param database provides access to stored user accounts
     * @return the user who successfully logged in or created an account
     */
    private static User logIn(Scanner scanner, Database database) {
        while (true) {
            System.out.println("1: Log in, 2: Create account");
            String start = scanner.nextLine();

            if (start.equals("1")) {
                System.out.println("Customer ID:");
                String id = scanner.nextLine();
                System.out.println("Password:");
                String password = scanner.nextLine();

                User user = database.getUser(id);
                if (user != null && user.getPassword().equals(password)) {
                    System.out.println("Welcome " + user.getFullName() + "!");
                    return user;
                }
                System.out.println("Wrong customer ID or password.");

            } else if (start.equals("2")) {
                System.out.println(
                        "Enter user information: full name, address, email, password, phone number (each on a new line):");
                User newUser = new User(scanner.nextLine(), scanner.nextLine(), scanner.nextLine(),
                        scanner.nextLine(), scanner.nextLine());
                database.giveCustomerId(newUser); // ID first...
                database.addUser(newUser); // ...then add, so it's stored under the right key

                System.out.println("Account created! Your customer ID is: " + newUser.getCustomerID());
                System.out.println("Welcome " + newUser.getFullName() + "!");
                return newUser; // logged in straight away
            } else {
                System.out.println("Invalid choice.");
            }
        }
    }

    /**
     * Removes the user's account from the database and saves the updated data.
     *
     * @param database database containing the account
     * @param user user whose account is to be removed
     */
    private static void removeAccount(Database database, User user) {

        System.out.println("Are you sure you want to remove your account? (y/n)");

        try {
            database.removeUser(user.getCustomerID());
            database.saveDatabaseAsJson();

            System.out.println("Your account has been removed.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error removing account: " + e.getMessage());
        }
    }

    /**
     * Prints the user's account and contact information.
     *
     * @param user1 user whose information is displayed
     */
    private static void showUserInfo(User user1) {
        System.out.printf("User added:%nName: %s%nAddress: %s%nEmail: %s%nCustomer ID: %s%nPhone: %s%n",
                user1.getFullName(), user1.getAddress(), user1.getEmail(), user1.getCustomerID(),
                user1.getPhoneNumber());
    }
}
