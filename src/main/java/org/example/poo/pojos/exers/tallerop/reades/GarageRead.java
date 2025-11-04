package org.example.poo.pojos.exers.tallerop.reades;

import org.example.poo.pojos.exers.tallerop.model.Garage;
import org.example.poo.pojos.exers.tallerop.model.Vehicule;
import org.example.poo.pojos.exers.tallerop.model.VehiculeType;

import java.util.Scanner;

public class GarageRead {

    public final Scanner scanner;
    public final VehiculeReader vehiculeReader;

    public GarageRead(Scanner scanner, VehiculeReader vehiculeReader) {
        this.scanner = scanner;
        this.vehiculeReader = vehiculeReader;
    }

    public Garage read(){
        System.out.println("Introduce los datos del garaje");
        String nameGarage = scanner.nextLine();

        System.out.println("Direccion del garaje");
        String direction = scanner.nextLine();

        System.out.println("Eliga su vehiculo");
        int option = scanner.nextInt();
        scanner.nextLine();

        Vehicule[] vehicules = new Vehicule[option];

        for (int i = 0; i < vehicules.length; i++) {
            vehicules[i] = vehiculeReader.read();
        }
        return new Garage(nameGarage, direction, vehicules);
    }

}
