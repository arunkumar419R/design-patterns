package designPatterns.structural.proxy;

public class PaymentProxy implements Payment {
    private String userType;
    private RealPaymentService realPaymentService = new RealPaymentService();
    public PaymentProxy(String userType) {
        this.userType = userType;
    }
    @Override
    public void pay(double amount) {
        if(amount > 10000 && !userType.equals("PREMIUM")) {
            System.out.println("Access denied");
            return;
        }
        realPaymentService.pay(amount);
    }
}
