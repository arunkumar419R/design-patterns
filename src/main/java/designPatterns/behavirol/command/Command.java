package designPatterns.behavirol.command;
/*
1. The Command Interface
Defines the standard method(s) every command object must support.
* */
public interface Command {
    void execute();
    void undo();
}
