package org.example.poo.pojos.exers.tallerop.model;

import java.util.Arrays;
import java.util.Objects;

public class Garage {
    private String name;
    private String direccion;
    private Vehicule[] vehicule;

    public Garage(String name, String direccion, Vehicule[] vehicule) {
        this.name = name;
        this.direccion = direccion;
        this.vehicule = vehicule;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public Vehicule[] getVehicule() {
        return vehicule;
    }

    public void setVehicule(Vehicule[] vehicule) {
        this.vehicule = vehicule;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Garage garage = (Garage) o;
        return Objects.equals(name, garage.name) && Objects.equals(direccion, garage.direccion) && Objects.deepEquals(vehicule, garage.vehicule);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, direccion, Arrays.hashCode(vehicule));
    }

    @Override
    public String toString() {
        return "Garage{" +
                "name='" + name + '\'' +
                ", direccion='" + direccion + '\'' +
                ", vehicule=" + Arrays.toString(vehicule) +
                '}';
    }
}

