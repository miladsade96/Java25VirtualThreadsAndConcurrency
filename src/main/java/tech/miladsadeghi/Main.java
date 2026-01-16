package main.java.tech.miladsadeghi;

import java.util.logging.Logger;

public class Main {

    private static final Logger logger = Logger.getLogger(String.valueOf(Main.class));

    private Main() {
        throw new IllegalStateException("Utility Class");
    }

    static void main() {
        logger.info("Java 25 Virtual Threads and Concurrency");
    }
}
