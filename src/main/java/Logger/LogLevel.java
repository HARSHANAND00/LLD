package Logger;

public enum LogLevel {
    Error(1),
    WARN(2),
    INFO(3),
    DEBUG(4);
    public final int priority;
    LogLevel(int priority){
        this.priority=priority;
    }
}
