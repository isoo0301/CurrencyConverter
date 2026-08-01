package org.example;

public class Main {
    public static void main(String[] args) throws Exception{
        CurrencyAPIClient client = new CurrencyAPIClient();
        String response = client.getExchangeRate("USD", "EUR");

        System.out.println(response);
    }
}