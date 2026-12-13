package designPatterns.structural.composite.ex1;

import java.util.ArrayList;
import java.util.List;

public class BatchPayment implements PaymentComponent {
    private String batchName;
    private List<PaymentComponent> payments = new ArrayList<>();

    public BatchPayment(String batchName) {
        this.batchName = batchName;
    }

    public void add(PaymentComponent paymentComponent){
        this.payments.add(paymentComponent);
    }

    public void remove(PaymentComponent paymentComponent){
        this.payments.remove(paymentComponent);
    }


    @Override
    public void process() {
        for (PaymentComponent paymentComponent : payments) {
            paymentComponent.process();
        }
        System.out.println("Total amount-"+getAmount());
    }

    @Override
    public double getAmount() {
        return this.payments.stream().mapToDouble(PaymentComponent::getAmount).sum();
    }
}
