package designPatterns.behavirol.chainofresponsibility;

// Handler 1: Team Lead (up to ₹5,000)
public class TeamLead extends Approver {

    @Override
    public void processExpense(double amount) {
        if(amount <= 5000) {
            System.out.println("Team Lead approved");
        }else if(nextApprover != null) {
            nextApprover.processExpense(amount);
        }
    }
}
