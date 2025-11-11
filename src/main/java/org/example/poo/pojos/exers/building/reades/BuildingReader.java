package org.example.poo.pojos.exers.building.reades;

import org.example.poo.pojos.exers.building.model.Apartament;
import org.example.poo.pojos.exers.building.model.Building;

import java.util.Scanner;

public class BuildingReader {
    private final Scanner scanner;
    private final ApartamentReader apartamentReader;

    public BuildingReader(Scanner scanner, ApartamentReader apartamentReader) {
        this.scanner = scanner;
        this.apartamentReader = apartamentReader;
    }

    public Building read() {
        System.out.println("Direccion: ");
        String addres = scanner.nextLine();

        System.out.println("Municipio: ");
        String municipality = scanner.nextLine();

        System.out.println("¿Numero de apartamentos?");
        int numApartaments = scanner.nextInt();
        Apartament[] apartaments = new Apartament[numApartaments];
        for (int i = 0; i < apartaments.length; i++) {
            apartaments[i] = apartamentReader.read();
        }
        return new Building(
                addres,
                municipality,
                apartaments
        );
    }

}
