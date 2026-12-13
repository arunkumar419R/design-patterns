package designPatterns.behavirol.chainofresponsibility;

public abstract class Approver {
    protected   Approver nextApprover;

    public void setNextApprover(Approver nextApprover) {
        this.nextApprover = nextApprover;
    }

    abstract public void processExpense(double amount);

}
