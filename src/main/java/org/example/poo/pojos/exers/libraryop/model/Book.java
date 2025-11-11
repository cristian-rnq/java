package org.example.poo.pojos.exers.libraryop.model;

import java.util.Arrays;
import java.util.Objects;

public class Book {
    private String isbn;
    private String titulo;
    private int age;
    private Author[] authors;

    public Book(String isbn, String titulo, int age, Author[] authors) {
        this.isbn = isbn;
        this.titulo = titulo;
        this.age = age;
        this.authors = authors;
    }

    public boolean hasAuthor(String nif){
        for (Author author : authors){
            if (author.getNif().equals(nif))
                return true;
        }
        return false;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public Author[] getAuthors() {
        return authors;
    }

    public void setAuthors(Author[] authors) {
        this.authors = authors;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Book book = (Book) o;
        return age == book.age && Objects.equals(isbn, book.isbn) && Objects.equals(titulo, book.titulo) && Objects.deepEquals(authors, book.authors);
    }

    @Override
    public int hashCode() {
        return Objects.hash(isbn, titulo, age, Arrays.hashCode(authors));
    }

    @Override
    public String toString() {
        return "Book{" +
                "isbn='" + isbn + '\'' +
                ", titulo='" + titulo + '\'' +
                ", age=" + age +
                ", authors=" + Arrays.toString(authors) +
                '}';
    }
}
