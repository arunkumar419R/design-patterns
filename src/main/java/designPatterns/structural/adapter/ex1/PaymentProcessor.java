package designPatterns.structural.adapter.ex1;

public interface PaymentProcessor {
    boolean processPayment(int accountNumber, int amount);
}
