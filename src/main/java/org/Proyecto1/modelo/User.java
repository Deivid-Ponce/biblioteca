package org.Proyecto1.modelo;

import java.util.ArrayList;
import java.util.List;

public class User {
    private String name;
    private String email;
    private String password;
    private List<Book> borrowedBooks;

    public User(String name, String email, String password) {
        this.name = name;
        this.email = email;
        this.password = password;
        this.borrowedBooks = new ArrayList<>();
    }


    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPassword() { return password; }

    public List<Book> getBorrowedBooks() { return borrowedBooks; }

    public void borrowBook(Book book) { borrowedBooks.add(book); }

    public void returnBook(Book book) { borrowedBooks.remove(book); }

    @Override
    public String toString() {
        return name + " (" + email + ")";
    }
}
