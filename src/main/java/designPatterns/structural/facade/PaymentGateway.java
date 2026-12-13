package designPatterns.structural.facade;

public class PaymentGateway {
    public void process(double amount) {
        System.out.println("Processing payment ₹" + amount);
    }
}
