package designPatterns.structural.adapter.ex1;


//legacy or 3rd party
public class RazorPay {
    public boolean pay(int accountNumber, int amount) {
        System.out.println("RazorPay processor");
        return true;
    }
}
