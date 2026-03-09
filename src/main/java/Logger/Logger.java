package Logger;

public abstract class Logger {
    int priority;
    Logger nextLogger;
    Logger(int priority, Logger nextLogger){
        this.priority=priority;
        this.nextLogger=nextLogger;
    }
    public void Log(int priority,String message){
        if(this.priority==priority && priority<=LogConfig.getLevel().priority){
            write(message);
            return;
        }
        if (nextLogger != null && this.priority<LogConfig.getLevel().priority) {
            nextLogger.Log(priority, message);
        }
    }
    public abstract void write(String message);
}
