package designPatterns.behavirol.chainofresponsibility;

// Handler 3: Director (anything above ₹25,000)
public class Director extends Approver {
    @Override
    public void processExpense(double amount) {
        System.out.println("Director approved");
    }
}
