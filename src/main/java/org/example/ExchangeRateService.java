package org.example;

import java.util.HashMap;

public class ExchangeRateService {

    private final CurrencyAPIClient client = new CurrencyAPIClient();

    public double convert(String from, String to, double amount) throws Exception {
        double exchangeRate = client.getExchangeRate(from, to);
        return amount * exchangeRate;
    }
}
