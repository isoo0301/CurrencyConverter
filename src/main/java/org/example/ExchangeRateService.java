package org.example;

import java.util.HashMap;

public class ExchangeRateService {

    private HashMap<String, Double> rates = new HashMap<>();

    public ExchangeRateService(){
        rates.put("USD_EUR", 0.92);
        rates.put("USD_KRW", 1380.0);
        rates.put("EUR_USD", 1.08);
    }

    public double getRate(String from, String to){
        String key = from + "_" + to;

        if(rates.containsKey(key)){
            return rates.get(key);
        }
        throw new IllegalArgumentException("Exchange rate not found");
    }
}
