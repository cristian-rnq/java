package org.example.poo.pojos.exers.banckop.reades;

import org.example.poo.pojos.exers.banckop.model.Account;
import org.example.poo.pojos.exers.banckop.model.Customer;

import java.util.Scanner;

public class AccountReader {
    private final Scanner scanner;
    private final CustomerReader customerReader;

    public AccountReader(Scanner scanner, CustomerReader customerReader) {
        this.scanner = scanner;
        this.customerReader = customerReader;
    }

    public Account read() {
        System.out.println("Iban: ");
        String iban = scanner.nextLine();

        System.out.println("Saldo: ");
        double balance = scanner.nextDouble();
        scanner.nextLine();

        Customer customers = customerReader.read();

        return new Account(
                iban,
                balance,
                customers
        );
    }
}
