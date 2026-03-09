package Logger;

public class Main {
    public static void main(String[] args) {

        // Build the chain (highest severity first)
        Logger loggerChain = new ErrorLogger(1,
                new WarnLogger(2,
                        new InfoLogger(3,
                                new DebugLogger(4, null)
                        )
                )
        );

        System.out.println("=== Current Log Level: WARN (2) ===");
        LogConfig.setLevel(LogLevel.WARN);  // Only ERROR + WARN allowed

        loggerChain.Log(1, "Database connection failed!");   // ERROR
        loggerChain.Log(2, "Disk space running low.");       // WARN
        loggerChain.Log(3, "User logged in.");               // INFO -> Blocked
        loggerChain.Log(4, "Debugging mode enabled.");       // DEBUG -> Blocked


        System.out.println("\n=== Changing Log Level to INFO (3) ===");
        LogConfig.setLevel(LogLevel.INFO); // ERROR + WARN + INFO allowed

        loggerChain.Log(1, "System crash detected!");        // ERROR
        loggerChain.Log(2, "Retrying operation...");         // WARN
        loggerChain.Log(3, "Application started.");          // INFO
        loggerChain.Log(4, "Cache miss count: 12");          // DEBUG -> Blocked


        System.out.println("\n=== Changing Log Level to DEBUG (4) ===");
        LogConfig.setLevel(LogLevel.DEBUG);;

        loggerChain.Log(1, "Critical exception!");           // ERROR
        loggerChain.Log(2, "Memory threshold at 85%.");      // WARN
        loggerChain.Log(3, "Session validated.");            // INFO
        loggerChain.Log(4, "Verbose debug trace...");        // DEBUG

    }
}
