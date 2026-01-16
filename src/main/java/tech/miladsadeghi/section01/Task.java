package main.java.tech.miladsadeghi.section01;

import java.time.Duration;
import java.util.logging.Logger;

public class Task {

    private static final Logger logger = Logger.getLogger(String.valueOf(Task.class));

    public static void ioIntensive(int i) {
        logger.info(() -> "Starting I/O task for: " + i);
        try {
            Thread.sleep(Duration.ofSeconds(10));
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        logger.info(() -> "Ending I/O task for: " + i);

    }

}
