package designPatterns.structural.proxy;

public class Test {
    public static void main(String[] args) {
        Payment payment1 = new PaymentProxy("NORMAL");
        Payment payment2 = new PaymentProxy("PREMIUM");

        payment1.pay(20000);
        payment2.pay(20000);

    }
}
