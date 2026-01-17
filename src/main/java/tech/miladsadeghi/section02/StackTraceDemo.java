package main.java.tech.miladsadeghi.section02;

public class StackTraceDemo {

    private StackTraceDemo() {
        throw new IllegalStateException("It can not be instantiated!");
    }

    static void main() {
        demo(Thread.ofPlatform());
    }

    private static void demo(Thread.Builder builder) {
        for (int i = 1; i <= 20; i++) {
            int j = i;
            builder.start(() -> Task.execute(j));
        }
    }
}
