package designPatterns.structural.decorator;

public class LoggingDecorator extends PaymentDecorator{

    public LoggingDecorator(PaymentProcessor paymentProcessor) {
        super(paymentProcessor);
    }

    public void processPayment(double amount) {
        System.out.println(
                "[LOG] Starting payment");
        super.processPayment(amount);
        System.out.println("[LOG] End payment");
    }
}
