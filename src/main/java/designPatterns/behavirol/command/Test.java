package designPatterns.behavirol.command;

import java.rmi.Remote;

public class Test {
    public static void main(String[] args) {
        Command lightCommand = new LightCommand(new Light());
        RemoteButton remote = new RemoteButton();
        remote.setCommand(lightCommand);
        remote.press();
        remote.pressUndo();

        Command musicSystemCommand = new MusicSystemCommand(new MusicSystem());
        remote.setCommand(musicSystemCommand);
        remote.press();
        remote.pressUndo();





    }
}
