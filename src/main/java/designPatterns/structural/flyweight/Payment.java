package designPatterns.structural.flyweight;

public class Payment {
    double amount;
    Currency currency;

    public Payment(double amount, Currency currency) {
        this.amount = amount;
        this.currency = currency;
    }


}
