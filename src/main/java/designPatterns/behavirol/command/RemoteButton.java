package designPatterns.behavirol.command;

/*
4. The Invoker (Triggers the Command)
Holds a command and triggers it without knowing what happens inside.
* */
public class RemoteButton  {
    private  Command command;

    public void setCommand(Command command) {
        this.command = command;
    }

    public void press() {
        command.execute();
    }

    public void pressUndo() {
        command.undo();
    }
}
