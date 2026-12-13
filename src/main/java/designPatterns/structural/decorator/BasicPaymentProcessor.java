package designPatterns.structural.decorator;

public class BasicPaymentProcessor implements PaymentProcessor {
    @Override
    public void processPayment(double amount) {
        System.out.println("Processing Payment- "+ amount);
    }
}
