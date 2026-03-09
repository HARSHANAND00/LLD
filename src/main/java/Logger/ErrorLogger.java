package Logger;

public class ErrorLogger extends Logger{
    ErrorLogger(int priority,Logger nextLogger){
        super(priority,nextLogger);
    }
    @Override
    public void write(String message) {
        System.out.println("[File][" + this.priority + "] Writing: " + message);
    }
}
