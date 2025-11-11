package org.example.poo.pojos.exers.banckop.reades;

import org.example.poo.pojos.exers.banckop.model.Account;
import org.example.poo.pojos.exers.banckop.model.Bank;

import java.util.Scanner;

public class BankReader {
    private final Scanner scanner;
    private final AccountReader accountReader;

    public BankReader(Scanner scanner, AccountReader accountReader) {
        this.scanner = scanner;
        this.accountReader = accountReader;
    }

    public Bank read() {
        System.out.println("Datos del banco ");

        System.out.println("Nombre banco: ");
        String nameBank = scanner.nextLine();

        int numAcounts;
        do {
            System.out.println("¿Cuantas cuentas?");
            numAcounts = scanner.nextInt();
            scanner.nextLine();
        } while (numAcounts < 1);

        Account[] accounts = new Account[numAcounts];
        for (int i = 0; i < accounts.length; i++) {
            accounts[i] = accountReader.read();
        }
        return new Bank(
                nameBank,
                accounts
        );
    }
}
