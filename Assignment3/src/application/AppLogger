
package controller;

import java.io.IOException;
import java.util.logging.ConsoleHandler;
import java.util.logging.FileHandler;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;

/**
 * Creates a logger for the toy store application.
 * Saves log messages to a file while the program runs.
 */
public class AppLogger {

    private static Logger logger;

    /**
     * Returns the application logger.
     * Creates the log file the first time it is needed.
     *
     * @return the application logger
     */
    public static Logger getLogger() {

        if (logger == null) {

            logger = Logger.getLogger("toystore");
            logger.setUseParentHandlers(false);
            logger.setLevel(Level.ALL);

            try {
                FileHandler fileHandler = new FileHandler("res/toystore.log", true);
                fileHandler.setFormatter(new SimpleFormatter());
                fileHandler.setLevel(Level.ALL);

                logger.addHandler(fileHandler);

            } catch (IOException e) {
                ConsoleHandler console = new ConsoleHandler();
                logger.addHandler(console);
                logger.warning("Could not create log file.");
            }
        }

        return logger;
    }
}
