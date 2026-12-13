package designPatterns.structural.adapter.ex1;

public class PayPal implements PaymentProcessor {
    @Override
    public boolean processPayment(int accountNumber, int amount) {
        System.out.printf("PayPal Payment for account number %d, amount %d\n", accountNumber, amount);
        return true;
    }
}
