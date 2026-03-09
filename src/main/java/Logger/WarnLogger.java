package Logger;

public class WarnLogger extends Logger {
    public WarnLogger(int priority, Logger nextLogger) {
        super(priority, nextLogger);
    }

    @Override
    public void write(String message) {
        System.out.println("[WARN][" + this.priority + "] " + message);
    }
}
