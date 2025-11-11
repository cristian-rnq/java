package org.example.poo.pojos.exers.banckop.model;

import java.util.Objects;

public class Account {
    private String iban;
    private double balance;
    private Customer customer;

    public Account(String iban, double balance, Customer customer) {
        this.iban = iban;
        this.balance = balance;
        this.customer = customer;
    }
    
    

    public String getIban() {
        return iban;
    }

    public void setIban(String iban) {
        this.iban = iban;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Account accounts = (Account) o;
        return Double.compare(balance, accounts.balance) == 0 && Objects.equals(iban, accounts.iban) && Objects.equals(customer, accounts.customer);
    }

    @Override
    public int hashCode() {
        return Objects.hash(iban, balance, customer);
    }

    @Override
    public String toString() {
        return "Accounts{" +
                "iban='" + iban + '\'' +
                ", balance=" + balance +
                ", customer=" + customer +
                '}';
    }
}
