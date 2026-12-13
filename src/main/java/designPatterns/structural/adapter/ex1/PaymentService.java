package designPatterns.structural.adapter.ex1;

public class PaymentService {
    private final PaymentProcessor paymentProcessor;
    public PaymentService(PaymentProcessor paymentProcessor) {
        this.paymentProcessor = paymentProcessor;
    }

    public boolean pay(int accountNumber, int amount) {
        return paymentProcessor.processPayment(accountNumber, amount);
    }
}
