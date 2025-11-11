package org.example.poo.pojos.exers.libraryop.reades;

import org.example.poo.pojos.exers.libraryop.model.Book;
import org.example.poo.pojos.exers.libraryop.model.Library;

import java.util.Scanner;

public class LibraryReader {
    private final Scanner scanner;
    private final BookRead bookRead;

    public LibraryReader(Scanner scanner, BookRead bookRead) {
        this.scanner = scanner;
        this.bookRead = bookRead;
    }

    public Library read(){
        System.out.println("Datos de la biblioteca");

        System.out.println("Nombre");
        String name = scanner.nextLine();

        int numBooks;
        do {
            System.out.println("Cuantos libros");
            numBooks = scanner.nextInt();
            scanner.nextLine();
        }while (numBooks <1);

        Book[] books = new Book[numBooks];
        for (int i = 0; i < books.length; i++) {
            books[i]=bookRead.read();
        }
        return new Library(
                name,
                books
        );
    }
}
