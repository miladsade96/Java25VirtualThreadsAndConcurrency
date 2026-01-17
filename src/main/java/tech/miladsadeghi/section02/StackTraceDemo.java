package main.java.tech.miladsadeghi.section02;

import main.java.tech.miladsadeghi.utils.CommonUtils;

import java.time.Duration;

public class StackTraceDemo {

    private StackTraceDemo() {
        throw new IllegalStateException("It can not be instantiated!");
    }

    static void main() {
        demo(Thread.ofVirtual());
        CommonUtils.sleep(Duration.ofSeconds(3));
    }

    private static void demo(Thread.Builder builder) {
        for (int i = 1; i <= 20; i++) {
            int j = i;
            builder.start(() -> Task.execute(j));
        }
    }
}
