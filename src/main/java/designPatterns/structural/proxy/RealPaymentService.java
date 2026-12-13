package designPatterns.structural.proxy;

public class RealPaymentService implements Payment{
    @Override
    public void pay(double amount) {
        System.out.println("paying " + amount);
    }
}
