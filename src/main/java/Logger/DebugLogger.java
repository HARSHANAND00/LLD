package Logger;

public class DebugLogger extends Logger {
    public DebugLogger(int priority, Logger nextLogger) {
        super(priority, nextLogger);
    }

    @Override
    public void write(String message) {
        System.out.println("[DEBUG][" + this.priority + "] " + message);
    }
}