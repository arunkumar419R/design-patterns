package designPatterns.structural.facade;

public class PaymentFacade {

    private UserValidationService validation =
            new UserValidationService();

    private FraudService fraud =
            new FraudService();

    private PaymentGateway gateway =
            new PaymentGateway();

    private NotificationService notification =
            new NotificationService();



    public void makePayment(String userId,
                            double amount) {

        validation.validate(userId);
        fraud.check(amount);
        gateway.process(amount);
        notification.send();
    }
}
