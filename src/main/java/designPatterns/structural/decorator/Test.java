package designPatterns.structural.decorator;

public class Test {
    public static void main(String[] args) {
        //basic
        /*PaymentProcessor paymentProcessor = new BasicPaymentProcessor();
        paymentProcessor.processPayment(500);*/


        //with logger
        /*PaymentProcessor paymentProcessor1 =  new LoggingDecorator(new BasicPaymentProcessor());
        paymentProcessor1.processPayment(500);*/

        //with logger and fraud detector
//       PaymentProcessor paymentProcessor2 =  new LoggingDecorator(
//               new FraudDetector(new BasicPaymentProcessor()));
//        paymentProcessor2.processPayment(1000);


        //with logger fraud limit check
        PaymentProcessor paymentProcessor3 = new LoggingDecorator(
                new FraudDetector(
                        new LimitCheckDecorator(
                                new BasicPaymentProcessor())));
        paymentProcessor3.processPayment(5000);
    }
}
