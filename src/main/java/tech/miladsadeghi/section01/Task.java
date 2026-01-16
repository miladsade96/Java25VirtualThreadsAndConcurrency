package main.java.tech.miladsadeghi.section01;

import java.time.Duration;
import java.util.logging.Logger;

public class Task {

    private static final Logger logger = Logger.getLogger(String.valueOf(Task.class));

    public static void ioIntensive(int i) throws InterruptedException {
        logger.info(() -> "Starting I/O task for: " + i);
        Thread.sleep(Duration.ofSeconds(10));
        logger.info(() -> "Ending I/O task for: " + i);

    }

}
