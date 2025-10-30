package org.example.poo.pojos.exers.institutoop.model;

import java.util.Arrays;
import java.util.Objects;

public class Highschool {
    private String name;
    private Studient[] studient;

    public Highschool(String name, Studient[] studient) {
        this.name = name;
        this.studient = studient;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Studient[] getStudient() {
        return studient;
    }

    public void setStudient(Studient[] studient) {
        this.studient = studient;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Highschool that = (Highschool) o;
        return Objects.equals(name, that.name) && Objects.deepEquals(studient, that.studient);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, Arrays.hashCode(studient));
    }

    @Override
    public String toString() {
        return "Highschool{" +
                "name='" + name + '\'' +
                ", studient=" + Arrays.toString(studient) +
                '}';
    }
}