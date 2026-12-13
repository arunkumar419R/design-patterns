package designPatterns.behavirol.chainofresponsibility;

public class Test {
    public static void main(String[] args) {
        Approver lead = new TeamLead();
        Approver manager = new Manager();
        Approver director = new Director();

        // Build the chain: Lead -> Manager -> Director
        lead.setNextApprover(manager);
        manager.setNextApprover(director);

        // Send requests only to the first handler
        lead.processExpense(2000);   // Handled by Team Lead
        lead.processExpense(15000);  // Passed to Manager
        lead.processExpense(80000);  // Passed to Director
    }
}
