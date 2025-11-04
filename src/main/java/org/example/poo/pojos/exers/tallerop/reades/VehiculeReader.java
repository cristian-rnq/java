package org.example.poo.pojos.exers.tallerop.reades;

import org.example.poo.pojos.exers.tallerop.model.Vehicule;
import org.example.poo.pojos.exers.tallerop.model.VehiculeType;

import java.util.Scanner;

public class VehiculeReader {
    public final Scanner scanner;

    public VehiculeReader(Scanner scanner) {
        this.scanner = scanner;
    }

    //el Vehicule read es simpre asi
    public Vehicule read() {
        System.out.println("Introduce los datos de los vehiculos");

        // el profe puso null ya lo explicara
        VehiculeType vehiculeType = null;
        do {
            System.out.println("Tipo de vehiculo");
            System.out.println("1.Moto");
            System.out.println("2.Coche");
            System.out.println("3.Camion");
            int option = scanner.nextInt();
            scanner.nextLine();

            //en este if se llama a vehicultype porque es enemarado
            if (option == 1) {
                vehiculeType = VehiculeType.Motorbike;
            } else if (option == 2) {
                vehiculeType = VehiculeType.Car;
            } else if (option == 3) {
                vehiculeType = VehiculeType.Truck;
            }else {
                System.out.println("opcion invalida");
            }

        } while (vehiculeType == null);
        //siempre hay que poner todos los datos que tiene vehicule

        System.out.println("Maxima velocidad");
        int maxSpeed = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Color del vehiculo");
        String color = scanner.nextLine();

        System.out.println("Matricula del coche");
        String plate = scanner.nextLine();

        return new Vehicule(vehiculeType,maxSpeed,color,plate);
    }
}
