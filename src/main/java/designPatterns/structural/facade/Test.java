package designPatterns.structural.facade;

public class Test {
    public static void main(String[] args) {
        PaymentFacade paymentFacade = new PaymentFacade();
        paymentFacade.makePayment("123", 1000);
    }
}
