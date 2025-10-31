package org.Proyecto1.servicio;

import org.Proyecto1.modelo.*;
import org.Proyecto1.excepciones.*;

import java.util.*;
import java.util.stream.Collectors;

public class Library {
    private List<Book> books;
    private List<Author> authors;
    private Map<String, User> users; // email -> user

    public Library() {
        books = new ArrayList<>();
        authors = new ArrayList<>();
        users = new HashMap<>();
    }

    // Agregar elementos
    public void addBook(Book book) throws DuplicateEntryException {
        if (books.stream().anyMatch(b -> b.getIsbn().equals(book.getIsbn()))) {
            throw new DuplicateEntryException("El libro ya existe: " + book.getTitle());
        }
        books.add(book);
        book.getAuthor().addBook(book);
    }

    public void addAuthor(Author author) throws DuplicateEntryException {
        if (authors.stream().anyMatch(a -> a.getFirstName().equals(author.getFirstName())
                && a.getLastName().equals(author.getLastName()))) {
            throw new DuplicateEntryException("El autor ya existe: " + author);
        }
        authors.add(author);
    }

    public void addUser(User user) throws DuplicateEntryException {
        if (users.containsKey(user.getEmail())) {
            throw new DuplicateEntryException("El usuario ya existe: " + user.getEmail());
        }
        users.put(user.getEmail(), user);
    }

    // Búsquedas usando streams
    public List<Book> findBooksByTitle(String title) {
        return books.stream()
                .filter(b -> b.getTitle().toLowerCase().contains(title.toLowerCase()))
                .collect(Collectors.toList());
    }

    public List<Book> findBooksByAuthor(String authorName) {
        return books.stream()
                .filter(b -> (b.getAuthor().getFirstName() + " " + b.getAuthor().getLastName())
                        .toLowerCase().contains(authorName.toLowerCase()))
                .collect(Collectors.toList());
    }

    public User getUserByEmail(String email) throws UserNotFoundException {
        if (!users.containsKey(email)) {
            throw new UserNotFoundException("Usuario no encontrado: " + email);
        }
        return users.get(email);
    }

    // Préstamo de libro
    public void borrowBook(String email, String isbn) throws BookNotAvailableException, UserNotFoundException {
        User user = getUserByEmail(email);
        Optional<Book> bookOpt = books.stream().filter(b -> b.getIsbn().equals(isbn)).findFirst();
        if (bookOpt.isEmpty()) {
            throw new BookNotAvailableException("Libro no disponible: " + isbn);
        }
        Book book = bookOpt.get();
        user.borrowBook(book);
        books.remove(book);
    }

    public void returnBook(String email, String isbn) throws UserNotFoundException {
        User user = getUserByEmail(email);
        Optional<Book> bookOpt = user.getBorrowedBooks().stream()
                .filter(b -> b.getIsbn().equals(isbn)).findFirst();
        bookOpt.ifPresent(book -> {
            user.returnBook(book);
            books.add(book);
        });
    }
}
