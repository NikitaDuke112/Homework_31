package com.duke;

import java.util.ArrayList;
import java.util.List;

public class Library {
    private List<Book> books;

    public Library() {
        books = new ArrayList<>();
    }

    public Library(List<Book> books) {
        this.books = books;
    }

    public void addBook(Book book){
        if (book == null) {
            throw new IllegalArgumentException("Book cannot be null");
        }

        if (books.contains(book)) {
            throw new IllegalArgumentException("Book already exists");
        }

        books.add(book);
    }

    public boolean removeBook(Book book) {
        if (book == null) {
            return false;
        }

        if (!books.contains(book)) {
            return false;
        }

        return books.remove(book);
    }

    public List<Book> getBooks(){
        return books;
    }

    public int getCountBook() {
        return books.size();
    }
}
