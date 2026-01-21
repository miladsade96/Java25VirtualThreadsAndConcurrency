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

    public static long timer(Runnable runnable) {
        long start = System.currentTimeMillis();
        runnable.run();
        long end = System.currentTimeMillis();
        return end - start;
    }
}
