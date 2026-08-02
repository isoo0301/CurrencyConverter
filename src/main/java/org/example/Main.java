package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception{

        Scanner scnr = new Scanner(System.in);

        System.out.print("From currency: ");
        String from = scnr.nextLine().toUpperCase();

        System.out.print("To currency: ");
        String to = scnr.nextLine().toUpperCase();

        System.out.println("Amount: ");
        double amount = scnr.nextDouble();

        ExchangeRateService service = new ExchangeRateService();
        double result = service.convert(from, to, amount);

        System.out.printf("%.2f %s = %.2f %s%n", amount, from, result, to);
    }
}