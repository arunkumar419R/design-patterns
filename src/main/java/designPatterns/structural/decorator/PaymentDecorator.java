package designPatterns.structural.decorator;

public abstract class PaymentDecorator implements PaymentProcessor {
    private PaymentProcessor paymentProcessor;

    public PaymentDecorator(PaymentProcessor paymentProcessor) {
        this.paymentProcessor = paymentProcessor;
    }

    public void processPayment(double amount) {
        paymentProcessor.processPayment(amount);
    }
}
