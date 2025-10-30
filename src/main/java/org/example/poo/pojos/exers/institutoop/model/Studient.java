package org.example.poo.pojos.exers.institutoop.model;

public class Studient {

    private String name;
    private String surname;
    private String location;

    public Studient(String name, String surname, String location) {
        this.name = name;
        this.surname = surname;
        this.location = location;
    }

    public String getName() {
        return name;
        // sacar un valor del objeto
    }

    public void setName(String name) {
        //el set cambia el valor del objeto
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

}


