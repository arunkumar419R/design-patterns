package designPatterns.behavirol.command;

/*
*
2. The Receiver (The One Doing the Real Work)
Contains the actual business logic to perform the action.
* */
public class Light {
    public void turnOn() {
        System.out.println("Light on");
    }

    public void turnOff() {
        System.out.println("Light off");
    }
}
