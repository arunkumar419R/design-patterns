package designPatterns.structural.decorator;

public class LimitCheckDecorator extends PaymentDecorator {
    public LimitCheckDecorator(PaymentProcessor paymentProcessor) {
        super(paymentProcessor);
    }

    @Override
    public void processPayment(double amount) {
        System.out.println("Validating payment limit---");
        if (amount < 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        super.processPayment(amount);
    }
}
