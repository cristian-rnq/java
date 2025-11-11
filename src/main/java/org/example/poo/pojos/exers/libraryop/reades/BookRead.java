package org.example.poo.pojos.exers.libraryop.reades;

import org.example.poo.pojos.exers.libraryop.model.Author;
import org.example.poo.pojos.exers.libraryop.model.Book;

import java.util.Scanner;

public class BookRead {
    private final Scanner scanner;
    private final AutorReader autorReader;

    public BookRead(Scanner scanner, AutorReader autorReader) {
        this.scanner = scanner;
        this.autorReader = autorReader;
    }

    public Book read() {

        System.out.println("Datos del libro");

        System.out.println("ISBN");
        String isbn = scanner.nextLine();

        System.out.println("Titulo");
        String title = scanner.nextLine();

        System.out.println("Año");
        int year = scanner.nextInt();
        scanner.nextLine();

        int numAuthors;

        do {
            System.out.println("¿Cuantos autores hay?");
            numAuthors = scanner.nextInt();
            scanner.nextLine();

        } while (numAuthors < 1);

        Author[] authors = new Author[numAuthors];
        for (int i = 0; i < authors.length; i++) {
            authors[i] = autorReader.read();
        }

        return new Book(
                isbn,
                title,
                year,
                authors
        );
    }
}
