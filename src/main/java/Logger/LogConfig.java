package Logger;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LogConfig {
    private static LogLevel currentLevel = LogLevel.INFO;
    public static LogLevel getLevel() {
        return currentLevel;
    }

    public static void setLevel(LogLevel level) {
        System.out.println("\n*** Log level changed to: " + level + " ***\n");
        currentLevel = level;
    }

}
