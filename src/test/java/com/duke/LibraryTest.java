package com.duke;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class LibraryTest {

    private Library library;
    private Book book1;
    private Book book2;

    @BeforeEach
    void setUp() {
        library = new Library();
        book1 = new Book("Java 1", "Nikita");
        book2 = new Book("Java 2", "Dima");
    }

    @Test
    void addBookSuccess() {
        library.addBook(book1);
        assertEquals(1, library.getCountBook(), "Count of books good 1");
        assertTrue(library.getBooks().contains(book1), "Books in library");
    }

    @Test
    void addBookNullBookThrowException() {
        assertThrows(IllegalArgumentException.class, () -> library.addBook(null), "Add null throw error");
    }

    @Test
    void addBookDuplicateBookThrowException() {
        library.addBook(book1);
        assertThrows(IllegalArgumentException.class, () -> library.addBook(book1), "Duplicate book throw error");
        assertEquals(1, library.getCountBook(), "Count of books good 1");
    }

    @Test
    void addBookDifferentBooks() {
        library.addBook(book1);
        library.addBook(book2);
        assertEquals(2, library.getCountBook(), "Count of books good 2");
    }

    @Test
    void removeBookSuccess() {
        library.addBook(book1);
        library.addBook(book2);

        boolean removed = library.removeBook(book1);

        assertTrue(removed, "Removed Book good");
        assertEquals(1, library.getCountBook(), "Count of books good 1");
        assertFalse(library.getBooks().contains(book1), "Books doesn't in library");
    }

    @Test
    void removeBookNotFound() {
        library.addBook(book1);

        boolean removed = library.removeBook(book2);

        assertFalse(removed, "Removed Book bad");
        assertEquals(1, library.getCountBook(), "Count of books good 1");
    }

    @Test
    void removeBookNullBookReturnFalse() {
        library.addBook(book1);

        boolean removed = library.removeBook(null);

        assertFalse(removed, "Removed Book (null) return false");
        assertEquals(1, library.getCountBook(), "Count of books good 1");
    }

    @Test
    void getBooksCountEmptyLibrary() {
        assertEquals(0, library.getCountBook(), "Count of books good 0");
    }

    @Test
    void getBooksCountWithBook() {
        library.addBook(book1);
        library.addBook(book2);
        assertEquals(2, library.getCountBook(), "Count of books good 2");
    }

    @Test
    void getBooksReturnCorrectList() {
        library.addBook(book1);
        library.addBook(book2);

        List<Book> books = library.getBooks();

        assertEquals(2, books.size(), "Count of books good 2");
        assertTrue(books.contains(book1), "Book book1 in library");
        assertTrue(books.contains(book2), "Book book2 in library");
    }
}