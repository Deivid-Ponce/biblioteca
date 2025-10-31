package org.Proyecto1;

import org.Proyecto1.modelo.*;
import org.Proyecto1.servicio.Library;
import org.Proyecto1.excepciones.*;

import java.util.List;

public class Main {
    public static void main(String[] args) {

        Library library = new Library();

        try {
            // Ponemos los autores en este Apartado
            Author author1 = new Author("Gabriel", "García Márquez", "Escritor colombiano, Premio Nobel.");
            Author author2 = new Author("J.K.", "Rowling", "Autora británica, famosa por Harry Potter.");

            library.addAuthor(author1);
            library.addAuthor(author2);

            // Creamos los libros
            Book book1 = new Book("Cien Años de Soledad", author1, 1967, "ISBN001");
            Book book2 = new Book("Harry Potter y la Piedra Filosofal", author2, 1997, "ISBN002");
            Book book3 = new Book("Harry Potter y la Cámara Secreta", author2, 1998, "ISBN003");

            library.addBook(book1);
            library.addBook(book2);
            library.addBook(book3);

            // Se crean ejemplos de usuarios
            User user1 = new User("Cesar Rocha", "cesar@mail.com", "12345");
            User user2 = new User("David Ponce", "david@mail.com", "abcde");

            library.addUser(user1);
            library.addUser(user2);

            // Mostrar todos los libros

            System.out.println("\n----- Todos los libros en la biblioteca -----");
            library.findBooksByTitle("").forEach(System.out::println);

            // Prestamos lo que son los libros

            library.borrowBook("cesar@mail.com", "ISBN001");
            library.borrowBook("david@mail.com", "ISBN002");

            System.out.println("\n----- Libros después de préstamos -----");
            library.findBooksByTitle("").forEach(System.out::println);

            System.out.println("\n----- Libros prestados a Cesar -----");
            user1.getBorrowedBooks().forEach(System.out::println);

            System.out.println("\n----- Libros prestados a David -----");
            user2.getBorrowedBooks().forEach(System.out::println);

            // Aqui devolvemos el libro

            library.returnBook("cesar@mail.com", "ISBN001");

            System.out.println("\n----- Libros después de devolución -----");
            library.findBooksByTitle("").forEach(System.out::println);

            // Buscamos lo que es libro por autor
            System.out.println("\n----- Buscar libros de J.K. Rowling -----");
            List<Book> rowlingBooks = library.findBooksByAuthor("Rowling");
            rowlingBooks.forEach(System.out::println);

        } catch (DuplicateEntryException | BookNotAvailableException | UserNotFoundException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}