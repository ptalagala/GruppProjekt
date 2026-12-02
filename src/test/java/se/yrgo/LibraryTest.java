package se.yrgo;

import org.junit.jupiter.api.Test;
import se.yrgo.model.Book;
import se.yrgo.model.LoanStatus;
import se.yrgo.service.Library;

import static org.junit.jupiter.api.Assertions.*;

public class LibraryTest {
    @Test
    public void testAddNewBookToLibrary() {
        Library library = new Library("Test Library");
        Book book1 = new Book("Introduction to Java Programming", "Y. Liang", "9781292469966", 1);

        library.addNewBook(book1);
        assertTrue(library.getBookList().contains(book1));
    }

    @Test
    public void testAddCopyOfSameBookToLibrary() {
        Library library = new Library("Test Library");
        Book book1 = new Book("Introduction to Java Programming", "Y. Liang", "9781292469966", 1);
        Book book2 = new Book("Introduction to Java Programming", "Y. Liang", "9781292469966", 2);

        library.addNewBook(book1);
        library.addNewBook(book2);

        assertTrue(library.getBookList().contains(book1));
        assertTrue(library.getBookList().contains(book2));
        assertEquals(2, library.getBookList().size());

    }

    @Test
    public void testAddExistingBookToLibrary() {

        Library library = new Library("Test Library");
        Book book1 = new Book("Introduction to Java Programming", "Y. Liang", "9781292469966", 1);
        Book book2 = new Book("Introduction to Java Programming", "Y. Liang", "9781292469966", 1);

        try {
            library.addNewBook(book1);
            library.addNewBook(book2);
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            System.out.println("IllegalArgumentException thrown");
        }

    }

    @Test
    public void testRemoveExistingBookFromLibrary() {
        Library library = new Library("Test Library");
        Book book1 = new Book("Introduction to Java Programming", "Y. Liang", "9781292469966", 1);
        library.addNewBook(book1);

        library.removeBook(book1);
        assertFalse(library.getBookList().contains(book1));
        assertEquals(0, library.getBookList().size());
    }

    @Test
    public void testRemoveNonExistingBookFromLibrary() {
        Library library = new Library("Test Library");
        Book book1 = new Book("Hello World!", "Unknown", "1231292469678", 1);

        try {
            library.removeBook(book1);
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            System.out.println("IllegalArgumentException thrown");
        }
    }

    @Test
    public void testGetAvailableBooksInLibrary() {
        Library library = new Library("Test Library");
        Book book1 = new Book("Introduction to Java Programming", "Y. Liang", "9781292469966", 1);
        Book book2 = new Book("Introduction to Java Programming", "Y. Liang", "9781292469966", 2);

        library.addNewBook(book1);
        library.addNewBook(book2);

        assertEquals(2, library.getBookByStatus(LoanStatus.AVAILABLE).size());

    }

    @Test
    public void testGetBorrowedBooksInLibrary() {

        Library library = new Library("Test Library");
        Book book1 = new Book("Introduction to Java Programming", "Y. Liang", "9781292469966", 1);
        Book book2 = new Book("Introduction to Java Programming", "Y. Liang", "9781292469966", 2);
        Book book3 = new Book("Spring Boot: Up and Running", "M. Heckler", "9781492076988", 1);

        library.addNewBook(book1);
        library.addNewBook(book2);
        library.addNewBook(book3);

        book1.setLoanStatus(LoanStatus.BORROWED);

        assertEquals(1, library.getBookByStatus(LoanStatus.BORROWED).size());

    }

}
