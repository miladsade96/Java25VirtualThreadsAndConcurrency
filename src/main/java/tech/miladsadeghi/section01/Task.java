package main.java.tech.miladsadeghi.section01;

import java.time.Duration;
import java.util.logging.Logger;

public class Task {

    private static final Logger logger = Logger.getLogger(String.valueOf(Task.class));

    public static void ioIntensive(int i) {
        System.out.println(("Starting I/O task for: " + Thread.currentThread().getName() + " | i: " + i));
        try {
            Thread.sleep(Duration.ofSeconds(60));
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println(("Ending I/O task for: " + Thread.currentThread().getName() + " | i: " + i));
    }

}
