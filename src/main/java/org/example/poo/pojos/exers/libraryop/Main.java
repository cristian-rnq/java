package org.example.poo.pojos.exers.libraryop;

import org.example.poo.pojos.exers.libraryop.model.Library;
import org.example.poo.pojos.exers.libraryop.reades.AutorReader;
import org.example.poo.pojos.exers.libraryop.reades.BookRead;
import org.example.poo.pojos.exers.libraryop.reades.LibraryReader;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        var scanner = new Scanner(System.in);
        AutorReader autorReader = new AutorReader(scanner);
        BookRead bookRead = new BookRead(scanner,autorReader);
        LibraryReader libraryReader = new LibraryReader(scanner,bookRead);

        Library library = libraryReader.read();
        System.out.println(library);
    }
}
