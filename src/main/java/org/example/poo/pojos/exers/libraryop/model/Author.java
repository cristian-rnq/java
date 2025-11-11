package org.example.poo.pojos.exers.libraryop.model;

import org.example.poo.pojos.exers.libraryop.reades.AutorReader;

import java.util.Objects;

public class Author {
    private String nif;
    private String name;
    private String surname;

    public Author(String nif, String name, String surname) {
        this.nif = nif;
        this.name = name;
        this.surname = surname;
    }

    public void showInfo() {
        System.out.println("Nif: ");
        System.out.println("Name: ");
        System.out.println("Surname: ");
    }

    public String getNif() {
        return nif;
    }

    public void setNif(String nif) {
        this.nif = nif;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Author autor = (Author) o;
        return Objects.equals(nif, autor.nif) && Objects.equals(name, autor.name) && Objects.equals(surname, autor.surname);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nif, name, surname);
    }

    @Override
    public String toString() {
        return "Autor{" +
                "nif='" + nif + '\'' +
                ", name='" + name + '\'' +
                ", surname='" + surname + '\'' +
                '}';
    }
}
