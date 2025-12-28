package util;


import java.util.logging.LogManager;
import java.io.InputStream;

public class LoggerConfig {
    static {
        try (InputStream is =
                     LoggerConfig.class.getClassLoader()
                             .getResourceAsStream("logging.properties")) {
            LogManager.getLogManager().readConfiguration(is);
        } catch (Exception ignored) {}
    }
}
