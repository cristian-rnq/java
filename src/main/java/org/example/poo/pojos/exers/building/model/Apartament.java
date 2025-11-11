package org.example.poo.pojos.exers.building.model;

import java.util.Arrays;
import java.util.Objects;

public class Apartament {
    private int plant;
    private String door;
    private Owner[] owners;


    public Apartament(int plant, String door, Owner[] owners) {
        this.plant = plant;
        this.door = door;
        this.owners = owners;
    }

    public int getPlant() {
        return plant;
    }

    public void setPlant(int plant) {
        this.plant = plant;
    }

    public String getDoor() {
        return door;
    }

    public void setDoor(String door) {
        this.door = door;
    }

    public Owner[] getOwners() {
        return owners;
    }

    public void setOwners(Owner[] owners) {
        this.owners = owners;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Apartament that = (Apartament) o;
        return plant == that.plant && Objects.equals(door, that.door) && Objects.deepEquals(owners, that.owners);
    }

    @Override
    public int hashCode() {
        return Objects.hash(plant, door, Arrays.hashCode(owners));
    }

    @Override
    public String toString() {
        return "Apartament{" +
                "plant=" + plant +
                ", door='" + door + '\'' +
                ", owners=" + Arrays.toString(owners) +
                '}';
    }
}
