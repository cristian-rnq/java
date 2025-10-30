package org.example.poo.pojos.exers.libraryop.model;

import java.util.Arrays;
import java.util.Objects;

public class Book {
    private String isbn;
    private String titulo;
    private int age;
    private Autor[] autores;

    public Book(String isbn, String titulo, int age, Autor[] autores) {
        this.isbn = isbn;
        this.titulo = titulo;
        this.age = age;
        this.autores = autores;
    }

    public Autor[] getAutores() {
        return autores;
    }

    public void setAutores(Autor[] autores) {
        this.autores = autores;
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

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Book book = (Book) o;
        return age == book.age && Objects.equals(isbn, book.isbn) && Objects.equals(titulo, book.titulo) && Objects.deepEquals(autores, book.autores);
    }

    @Override
    public int hashCode() {
        return Objects.hash(isbn, titulo, age, Arrays.hashCode(autores));
    }

    @Override
    public String toString() {
        return "Book{" +
                "isbn='" + isbn + '\'' +
                ", titulo='" + titulo + '\'' +
                ", age=" + age +
                ", autores=" + Arrays.toString(autores) +
                '}';
    }
}
