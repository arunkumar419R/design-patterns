package designPatterns.structural.adapter.ex1;

public class Stripe implements PaymentProcessor {
    @Override
    public boolean processPayment(int accountNumber, int amount) {
        System.out.println("Stripe processPayment");
        return true;
    }
}
