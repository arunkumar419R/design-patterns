package designPatterns.behavirol.chainofresponsibility;

// Handler 2: Manager (up to ₹25,000)
public class Manager extends Approver{
    @Override
    public void processExpense(double amount) {
        if(amount <= 25000) {
            System.out.println("Manager approved");
        }else if(nextApprover != null) {
            nextApprover.processExpense(amount);
        }
    }
}
