package designPatterns.behavirol.command;

public class MusicSystemCommand implements Command {
    private final MusicSystem musicSystem;

    public MusicSystemCommand(MusicSystem musicSystem) {
        this.musicSystem = musicSystem;
    }
    @Override
    public void execute() {
        musicSystem.play();
    }

    @Override
    public void undo() {
    musicSystem.pause();
    }
}
