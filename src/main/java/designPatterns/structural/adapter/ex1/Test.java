package designPatterns.structural.adapter.ex1;

public class Test {
    PaymentService paymentService;
    public static void main(String[] args) {
//        PaymentService paymentService = new PaymentService(new PayPal());
//        paymentService.pay(1001,19);


        PaymentService paymentService1 = new PaymentService(new RazorPayAdapter(new RazorPay()));
        paymentService1.pay(1001,19);

    }
}
