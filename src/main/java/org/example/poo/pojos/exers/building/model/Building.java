package org.example.poo.pojos.exers.building.model;

import java.util.Arrays;
import java.util.Objects;

public class Building {
    private String addres;
    private String municipality;
    private Apartament[] apartaments;

    public Building(String addres, String municipality, Apartament[] apartaments) {
        this.addres = addres;
        this.municipality = municipality;
        this.apartaments = apartaments;
    }

    public String getMunicipality() {
        return municipality;
    }

    public void setMunicipality(String municipality) {
        this.municipality = municipality;
    }

    public String getAddres() {
        return addres;
    }

    public void setAddres(String addres) {
        this.addres = addres;
    }

    public Apartament[] getApartaments() {
        return apartaments;
    }

    public void setApartaments(Apartament[] apartaments) {
        this.apartaments = apartaments;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Building building = (Building) o;
        return Objects.equals(addres, building.addres) && Objects.equals(municipality, building.municipality) && Objects.deepEquals(apartaments, building.apartaments);
    }

    @Override
    public int hashCode() {
        return Objects.hash(addres, municipality, Arrays.hashCode(apartaments));
    }

    @Override
    public String toString() {
        return "Building{" +
                "addres='" + addres + '\'' +
                ", municipality='" + municipality + '\'' +
                ", apartaments=" + Arrays.toString(apartaments) +
                '}';
    }
}
