package designPatterns.structural.flyweight;

import java.util.HashMap;
import java.util.Map;


/*
* Flyweight Design Pattern

The Flyweight Pattern is used when you have a large number of similar objects and want to save memory by sharing common data.

Think:

Instead of creating 10,000 identical objects, create one shared object and reuse it.
* */
public class CurrencyFactory {
    public static Map<String,Currency > currencyCache = new HashMap<>();

    public static Currency getCurrency(String code, String symbol){
        if(!currencyCache.containsKey(code)){
            Currency currency = new Currency(code,symbol);
            System.out.println("Creating currency with code "+code+" and symbol "+symbol);
            currencyCache.put(code,currency);
        }
        return currencyCache.get(code);
    }
}
