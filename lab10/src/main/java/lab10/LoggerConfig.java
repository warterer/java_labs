package lab10;

import java.io.IOException;
import java.util.logging.*;

public class LoggerConfig {
    private static final Logger LOGGER = Logger.getLogger("lab10");

    static {
        System.setProperty("java.util.logging.SimpleFormatter.format",
                "%1$tF %1$tT %4$-7s %5$s%6$s%n");

        LOGGER.setLevel(Level.FINE);
        LOGGER.setUseParentHandlers(false);

        ConsoleHandler console = new ConsoleHandler();
        console.setLevel(Level.WARNING);
        LOGGER.addHandler(console);

        try {
            FileHandler file = new FileHandler("app.log", true);
            file.setLevel(Level.FINE);
            file.setEncoding("UTF-8");
            file.setFormatter(new SimpleFormatter());
            LOGGER.addHandler(file);
        } catch (IOException e) {
            LOGGER.warning("Не вдалося створити файл логу: " + e.getMessage());
        }
    }

    private LoggerConfig() {
    }

    public static Logger getLogger() {
        return LOGGER;
    }
}
