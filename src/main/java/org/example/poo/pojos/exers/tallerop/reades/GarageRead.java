package org.example.poo.pojos.exers.tallerop.reades;

import org.example.poo.pojos.exers.tallerop.model.Garage;
import org.example.poo.pojos.exers.tallerop.model.Vehicle;

import java.util.Scanner;

public class GarageRead {

    public final Scanner scanner;
    public final VehiculeReader vehiculeReader;

    public GarageRead(Scanner scanner, VehiculeReader vehiculeReader) {
        this.scanner = scanner;
        this.vehiculeReader = vehiculeReader;
    }

}

