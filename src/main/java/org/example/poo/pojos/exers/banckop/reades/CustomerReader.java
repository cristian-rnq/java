package org.example.poo.pojos.exers.banckop.reades;

import org.example.poo.pojos.exers.banckop.model.Customer;

import java.util.Scanner;

public class CustomerReader {
    private final Scanner scanner;

    public CustomerReader(Scanner scanner) {
        this.scanner = scanner;
    }

    public Customer read() {

        System.out.println("Nif: ");
        String nif = scanner.nextLine();

        System.out.println("Name :");
        String name = scanner.nextLine();

        System.out.println("Surname : ");
        String surname = scanner.nextLine();

        return new Customer(
                nif,
                name,
                surname
        );
    }
}
