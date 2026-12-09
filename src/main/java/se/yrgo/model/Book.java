package se.yrgo.model;

import java.util.Objects;

/**
 * Represents one physical copy of a book, including its details
 * and current loan status.
 */
public class Book implements Comparable<Book> {
    private String title;
    private String author;
    private String isbn;
    private int copyNo;
    private LoanStatus loanStatus;

    /**
     * Creates an available copy of a book.
     *
     * @param title book title
     * @param author book author
     * @param isbn ISBN with 10 or 13 characters
     * @param copyNo copy number for this book
     * @throws IllegalArgumentException if the title or author is blank, or the ISBN length is invalid
     */
    public Book(String title, String author, String isbn, int copyNo) {
        if (!title.trim().isEmpty()) {
            this.title = title.trim();
        } else {
            throw new IllegalArgumentException("Title cannot be empty.");
        }

        if (!author.trim().isEmpty()) {
            this.author = author.trim();
        } else {
            throw new IllegalArgumentException("Author cannot be empty.");
        }

        if (isbn.trim().length() == 13 || isbn.trim().length() == 10) {
            this.isbn = isbn.trim();
        } else {
            throw new IllegalArgumentException("Invalid ISBN format.");
        }

        this.copyNo = copyNo;
        this.loanStatus = LoanStatus.AVAILABLE;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getIsbn() {
        return isbn;
    }

    public int getCopyNo() {
        return copyNo;
    }

    public LoanStatus getLoanStatus() {
        return loanStatus;
    }

    public void setLoanStatus(LoanStatus loanStatus) {
        this.loanStatus = loanStatus;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass())
            return false;
        Book book = (Book) o;
        return copyNo == book.copyNo && Objects.equals(title, book.title) && Objects.equals(author, book.author)
                && Objects.equals(isbn, book.isbn);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, author, isbn, copyNo);
    }

    @Override
    public String toString() {
        return "Title: " + title + ", Author: " + author + ", ISBN: " + isbn + ", Copy No: " + copyNo;
    }

    @Override
    public int compareTo(Book o) {
        return this.title.compareTo(o.title);
    }
}
