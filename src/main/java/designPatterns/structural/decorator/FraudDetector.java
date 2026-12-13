package designPatterns.structural.decorator;

public class FraudDetector extends PaymentDecorator {

    public FraudDetector(PaymentProcessor paymentProcessor) {
        super(paymentProcessor);
    }

    public void processPayment(double amount) {
        System.out.println(
                "[FRAUD] Validating payment");
        super.processPayment(amount);
    }
}
