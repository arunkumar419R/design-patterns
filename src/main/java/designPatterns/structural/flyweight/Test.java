package designPatterns.structural.flyweight;

public class Test {



    public static void main(String[] args) {
        Payment p1 = new Payment(1000, CurrencyFactory.getCurrency("IND", "$"));
        Payment p2 = new Payment(2000, CurrencyFactory.getCurrency("IND", "$"));
        Payment p3 = new Payment(2000, CurrencyFactory.getCurrency("IND", "$"));
    }
}
