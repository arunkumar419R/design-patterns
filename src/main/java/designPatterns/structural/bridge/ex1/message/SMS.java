package designPatterns.structural.bridge.ex1.message;

public class SMS implements MessageSender{
    private String message;
    public SMS(String message){
        this.message = message;
    }
    @Override
    public void send(String message) {
        System.out.println("SMS sending "+message);
    }
}
