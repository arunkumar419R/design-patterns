package designPatterns.structural.adapter.ex1;

public class RazorPayAdapter implements PaymentProcessor{
    private final RazorPay razorPay;

    RazorPayAdapter(RazorPay razorPay){
        this.razorPay = razorPay;
    }
    @Override
    public boolean processPayment(int accountNumber, int amount) {
        return razorPay.pay(accountNumber,amount);
    }
}
