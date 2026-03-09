package Logger;

public class InfoLogger extends Logger {
    public InfoLogger(int priority, Logger nextLogger) {
        super(priority, nextLogger);
    }

    @Override
    public void write(String message) {
        System.out.println("[INFO][" + this.priority + "] " + message);
    }
}
