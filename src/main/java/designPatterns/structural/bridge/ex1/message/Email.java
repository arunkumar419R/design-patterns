package designPatterns.structural.bridge.ex1.message;

public class Email implements MessageSender {
    private String message;

    public Email(String message) {
        this.message = message;
    }
    @Override
    public void send(String message) {
        System.out.println("Email sending " +message);
    }
}
