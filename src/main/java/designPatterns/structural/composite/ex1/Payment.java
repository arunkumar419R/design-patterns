package designPatterns.structural.composite.ex1;

public class Payment implements PaymentComponent {
    private final int accountNumber;
    private double amount;


    public Payment(int accountNumber, double amount) {
        this.accountNumber = accountNumber;
        this.amount = amount;
    }

    @Override
    public void process() {
        System.out.println("Payment for account " + accountNumber + " with amount " + amount);
    }

    @Override
    public double getAmount() {
        return amount;
    }
}
