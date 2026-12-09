package se.yrgo.service;

import java.util.*;
import se.yrgo.model.Book;
import se.yrgo.model.LoanStatus;

/** Manages a library's book collection and supports filtering by loan status. */
public class Library {
    private String libraryName;
    private List<Book> bookList;
    // private List<User> libraryUser;

    /**
     * Creates a library with an empty book collection.
     *
     * @param libraryName name of the library
     */
    public Library(String libraryName) {
        this.libraryName = libraryName;
        this.bookList = new ArrayList<>();
    }

    public String getLibraryName() {
        return libraryName;
    }

    public List<Book> getBookList() {
        return bookList;
    }

    /**
     * Returns the books whose loan status matches the given status.
     *
     * @param loanStatus status by which to filter the books
     * @return a list of books with the requested status
     */
    public List<Book> getBookByStatus(LoanStatus loanStatus) {
        return bookList.stream().filter(book -> book.getLoanStatus() == loanStatus).toList();
    }

    @Override
    public String toString() {
        return "Library{" +
                "libraryName='" + libraryName + '\'' +
                ", bookList=" + bookList +
                '}';
    }

    /**
     * Adds a book to the library.
     *
     * @param book book to add
     * @throws IllegalArgumentException if an equal book already exists
     */
    public void addNewBook(Book book) {
        if (!bookList.isEmpty() && bookExists(book)) {
            throw new IllegalArgumentException("Book already exists!");
        }
        bookList.add(book);
        System.out.println("Book added!");
    }

    /**
     * Removes a book from the library.
     *
     * @param book book to remove
     * @throws IllegalArgumentException if the book is not in the library
     */
    public void removeBook(Book book) {
        if (!bookList.isEmpty() && bookExists(book)) {
            bookList.remove(book);
            System.out.println("Book removed!");
        } else {
            throw new IllegalArgumentException("Book not available to remove!");
        }
    }

    /**
     * Checks whether an equal book is present in the library.
     *
     * @param book book to look for
     * @return {@code true} if the book is present; otherwise, {@code false}
     */
    public boolean bookExists(Book book) {
        return bookList.contains(book);
    }
}
