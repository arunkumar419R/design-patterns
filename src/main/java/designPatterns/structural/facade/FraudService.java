package designPatterns.structural.facade;

public class FraudService {
    public void check(double amount) {
        System.out.println("Fraud check for ₹" + amount);
    }
}
