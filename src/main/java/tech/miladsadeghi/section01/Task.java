package main.java.tech.miladsadeghi.section01;

import java.time.Duration;

public class Task {

    private Task() {
        throw new IllegalStateException("It can not be instantiated!");
    }

    public static void ioIntensive(int i) {
        System.out.println(("Starting I/O task for: " + Thread.currentThread() + " | i: " + i));
        try {
            Thread.sleep(Duration.ofSeconds(10));
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println(("Ending I/O task for: " + Thread.currentThread() + " | i: " + i));
    }

}
