package main.java.tech.miladsadeghi.section02;

import main.java.tech.miladsadeghi.utils.CommonUtils;

import java.time.Duration;

public class Task {

    private Task() {
        throw new IllegalStateException("It can not be instantiated!");
    }

    public static void execute(int i) {
        System.out.println("Starting task " + i);

        try {
            method1(i);
        } catch (Exception e) {
//            System.out.println("Error for " + i + " --- " + e);
            throw e;
        }

        System.out.println("Ending task " + i);
    }

    private static void method1(int i) {
        CommonUtils.sleep(Duration.ofMillis(300));
        try {
            method2(i);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private static void method2(int i) {
        CommonUtils.sleep(Duration.ofMillis(100));
        method3(i);
    }

    private static void method3(int i) {
        CommonUtils.sleep(Duration.ofMillis(500));
        if (i == 4) {
            throw new IllegalArgumentException("Illegal Argument - i can not be 4");
        }
    }
}
