package org.example.poo.pojos.exemun;

import java.util.Objects;

public class Person {
    private String name;
    private String surname;
    private CivilState civilState;
    private String dni;
    int age;

    public Person(String name, String surname, CivilState civilState, String dni, int age) {
        this.name = name;
        this.surname = surname;
        this.civilState = civilState;
        this.dni = dni;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public CivilState getCivilState() {
        return civilState;
    }

    public void setCivilState(CivilState civilState) {
        this.civilState = civilState;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void hellowPerson() {
        System.out.println("Hola, soy " + name + " " +surname + " y mi dni es : " + dni);
    }

    public void goodBye() {
        System.out.println("Hasta la proxima firmado : " + name);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Person person = (Person) o;
        return age == person.age && Objects.equals(name, person.name) && Objects.equals(surname, person.surname) && civilState == person.civilState && Objects.equals(dni, person.dni);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, surname, civilState, dni, age);
    }

    @Override
    public String toString() {
        return "Person{" +
                "name='" + name + '\'' +
                ", surname='" + surname + '\'' +
                ", civilState=" + civilState +
                ", dni='" + dni + '\'' +
                ", age=" + age +
                '}';
    }
}
