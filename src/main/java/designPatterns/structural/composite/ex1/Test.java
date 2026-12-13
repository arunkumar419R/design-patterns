package designPatterns.structural.composite.ex1;

public class Test {
    public static void main(String[] args) {
//        Payment payment1 = new Payment(1,100);
//        Payment payment2 = new Payment(2,200);
//        Payment payment3 = new Payment(3,300);
//        Payment payment4 = new Payment(4,400);
//
//        BatchPayment salaryBatch = new BatchPayment("salaryBatch");
//        salaryBatch.add(payment1);
//        salaryBatch.add(payment2);
//        salaryBatch.add(payment3);
//        salaryBatch.add(payment4);
//        salaryBatch.process();



        Payment payment1 = new Payment(1,100);
        Payment payment2 = new Payment(2,200);
        Payment payment3 = new Payment(3,300);
        Payment payment4 = new Payment(4,400);

        BatchPayment salaryBatch = new BatchPayment("salaryBatch");
        salaryBatch.add(payment1);
        salaryBatch.add(payment2);

        BatchPayment vendorBatch = new BatchPayment("vendorBatch");
        vendorBatch.add(payment3);
        vendorBatch.add(payment4);

        BatchPayment corporateBatch = new BatchPayment("corporateBatch");
        corporateBatch.add(salaryBatch);
        corporateBatch.add(vendorBatch);
        corporateBatch.process();

    }
}
