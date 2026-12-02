package se.yrgo;

import org.junit.jupiter.api.Test;
import se.yrgo.model.User;
import se.yrgo.model.Book;

import static org.junit.jupiter.api.Assertions.*;

public class UserTest {

    @Test
    public void testCreateUser() {
        User user = new User("Patrik Andersson", "Main Street 1",
                "patrik@email.com", "password123", "0701234567");

        assertEquals("Patrik Andersson", user.getFullName());
        assertEquals("Main Street 1", user.getAddress());
        assertEquals("patrik@email.com", user.getEmail());
        assertEquals("password123", user.getPassword());
        assertEquals("0701234567", user.getPhoneNumber());
    }

    @Test
    public void testSetFullName() {
        User user = new User("Patrik", "Street 1", "test@email.com",
                "password", "0701234567");

        user.setFullName("John Andersson");

        assertEquals("John Andersson", user.getFullName());
    }

    @Test
    public void testSetAddress() {
        User user = new User("Patrik", "Street 1", "test@email.com",
                "password", "0701234567");

        user.setAddress("Street 2");

        assertEquals("Street 2", user.getAddress());
    }

    @Test
    public void testSetEmail() {
        User user = new User("Patrik", "Street 1", "test@email.com",
                "password", "0701234567");

        user.setEmail("new@email.com");

        assertEquals("new@email.com", user.getEmail());
    }

    @Test
    public void testSetPassword() {
        User user = new User("Patrik", "Street 1", "test@email.com",
                "password", "0701234567");

        user.setPassword("newPassword");

        assertEquals("newPassword", user.getPassword());
    }

    @Test
    public void testSetPhoneNumber() {
        User user = new User("Patrik", "Street 1", "test@email.com",
                "password", "0701234567");

        user.setPhoneNumber("0739876543");

        assertEquals("0739876543", user.getPhoneNumber());
    }

    @Test
    public void testSetCustomerID() {
        User user = new User("Patrik", "Street 1", "test@email.com",
                "password", "0701234567");

        user.setCustomerID("1001");

        assertEquals("1001", user.getCustomerID());
    }

    @Test
    public void testAddBorrowedBook() {
        User user = new User("Patrik", "Street 1", "test@email.com",
                "password", "0701234567");

        Book book = new Book("Java Programming", "Y. Liang", "1234567890", 1);

        user.addBorrowedBook(book);

        assertTrue(user.getBorrowedBooks().contains(book));
        assertEquals(1, user.getBorrowedBooks().size());
    }

    @Test
    public void testRemoveBorrowedBook() {
        User user = new User("Patrik", "Street 1", "test@email.com",
                "password", "0701234567");

        Book book = new Book("Java Programming", "Y. Liang", "1234567890", 1);

        user.addBorrowedBook(book);
        user.removeBorrowedBook(book);

        assertFalse(user.getBorrowedBooks().contains(book));
        assertEquals(0, user.getBorrowedBooks().size());
    }

    @Test
    public void testBorrowedBooksInitiallyEmpty() {
        User user = new User("Patrik", "Street 1", "test@email.com",
                "password", "0701234567");

        assertTrue(user.getBorrowedBooks().isEmpty());
    }
}