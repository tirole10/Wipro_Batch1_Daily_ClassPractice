package frameworkDemo;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Log4jDemo {

    // Logger Object Create
    static Logger logger =
    LogManager.getLogger(Log4jDemo.class);

    public static void main(String[] args) {

        logger.info("Browser Opened");

        logger.warn("This is Warning");

        logger.error("Login Failed");

        logger.info("Test Completed");
    }
}