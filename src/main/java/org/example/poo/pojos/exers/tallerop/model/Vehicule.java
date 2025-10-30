package org.example.poo.pojos.exers.tallerop.model;

import java.util.Objects;

public class Vehicule {

    private VehiculeType vehiculo;
    private int velocidad;
    private String color;
    private String matricula;

    public Vehicule(VehiculeType vehiculo, int velocidad, String color, String matricula) {
        this.vehiculo = vehiculo;
        this.velocidad = velocidad;
        this.color = color;
        this.matricula = matricula;
    }

    public int getVelocidad() {
        return velocidad;
    }

    public void setVelocidad(int velocidad) {
        this.velocidad = velocidad;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public VehiculeType getVehiculo() {
        return vehiculo;
    }

    public void setVehiculo(VehiculeType vehiculo) {
        this.vehiculo = vehiculo;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Vehicule vehicule = (Vehicule) o;
        return velocidad == vehicule.velocidad && Objects.equals(vehiculo, vehicule.vehiculo) && Objects.equals(color, vehicule.color) && Objects.equals(matricula, vehicule.matricula);
    }

    @Override
    public int hashCode() {
        return Objects.hash(vehiculo, velocidad, color, matricula);
    }

    @Override
    public String toString() {
        return "Vehicule{" +
                "vehiculo='" + vehiculo + '\'' +
                ", velocidad=" + velocidad +
                ", color='" + color + '\'' +
                ", matricula='" + matricula + '\'' +
                '}';
    }
}
