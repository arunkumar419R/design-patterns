package designPatterns.structural.bridge.ex1.message;

public class WhatsApp implements MessageSender{
    private String message;
    public WhatsApp(String message){
        this.message = message;
    }
    @Override
    public void send(String message) {
        System.out.println("Whats app message  sending "+message);
    }
}
