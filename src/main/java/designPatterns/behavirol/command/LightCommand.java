package designPatterns.behavirol.command;

/*
3. Concrete Commands
Bind a specific action to a receiver object.
* */
public class LightCommand implements Command {
    private final Light light;
    public LightCommand(Light light) {
        this.light = light;
    }
    @Override
    public void execute() {
        light.turnOn();
    }

    @Override
    public void undo() {
        light.turnOff();
    }
}
