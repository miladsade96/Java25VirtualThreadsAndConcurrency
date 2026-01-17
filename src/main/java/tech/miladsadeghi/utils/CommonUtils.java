package main.java.tech.miladsadeghi.utils;

import java.time.Duration;

public class CommonUtils {

    private CommonUtils() {
        throw new IllegalStateException("Utility Class!");
    }

    public static void sleep(Duration duration) {
        try {
            Thread.sleep(duration);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
