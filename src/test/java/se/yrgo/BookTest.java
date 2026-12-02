package se.yrgo;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import se.yrgo.model.Book;
import se.yrgo.model.LoanStatus;

import static org.junit.jupiter.api.Assertions.*;

public class BookTest {
    @Test
    public void testNewBookStatusAsAvailable() {
        Book book = new Book("Introduction to Java", "K. Philips", "1345398457392", 1);
        assertEquals(LoanStatus.AVAILABLE, book.getLoanStatus());
    }

    @Test
    public void testEqualBookCopies() {
        Book book1 = new Book("Introduction to Java Programming", "Y. Liang", "9781292469966", 1);
        Book book2 = new Book("Introduction to Java Programming", "Y. Liang", "9781292469966", 1);
        assertEquals(book1, book2);
    }

    @Test
    public void testUnequalBookCopies() {
        Book book1 = new Book("Introduction to Java Programming", "Y. Liang", "9781292469966", 1);
        Book book2 = new Book("Introduction to Java Programming", "Y. Liang", "9781292469966", 2);
        Book book3 = new Book("Spring Boot: Up and Running", "M. Heckler", "9781492076988", 1);
        assertNotEquals(book1, book2);
        assertNotEquals(book1, book3);
    }

    @Test
    public void testUnequalBooks() {
        Book book1 = new Book("Introduction to Java Programming", "Y. Liang", "9781292469966", 1);
        Book book3 = new Book("Spring Boot: Up and Running", "M. Heckler", "9781492076988", 1);
        assertNotEquals(book1, book3);
    }

    @Test
    public void testNewBookWithBlankTitle() {
        try {
            Book book1 = new Book("", "Y. Liang", "9781292469966", 1);
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            System.out.println("IllegalArgumentException thrown");
        }
    }

    @Test
    public void testNewBookWithBlankAuthor() {
        try {
            Book book1 = new Book("Introduction to Java Programming", " ", "9781292469966", 1);
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            System.out.println("IllegalArgumentException thrown");
        }
    }

    @ParameterizedTest
    @ValueSource(strings = { "1234567890", "1234567890123" })
    public void testNewBookWithValidIsbn(String isbn) {
        Book book1 = new Book("Introduction to Java Programming", "Y. Liang", isbn, 1);
        assertEquals(isbn, book1.getIsbn());
    }

    @ParameterizedTest
    @ValueSource(strings = { "123456789", "12345678901", "123456789012", "12345678901234" })
    public void testNewBookWithInvalidIsbn(String isbn) {
        try {
            Book book1 = new Book("Introduction to Java Programming", "Y. Liang", isbn, 1);
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            System.out.println("IllegalArgumentException thrown");
        }
    }
}
