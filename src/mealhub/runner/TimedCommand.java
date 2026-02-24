package mealhub.runner;

public class TimedCommand {

    private final int timestamp;
    private final String rawCommand;

    public TimedCommand(int timestamp, String rawCommand) {
        this.timestamp = timestamp;
        this.rawCommand = rawCommand;
    }

    public int getTimestamp() {
        return timestamp;
    }

    public String getRawCommand() {
        return rawCommand;
    }
}
