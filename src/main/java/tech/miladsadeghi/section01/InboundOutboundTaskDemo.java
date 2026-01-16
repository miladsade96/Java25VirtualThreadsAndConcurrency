package main.java.tech.miladsadeghi.section01;

public class InboundOutboundTaskDemo {

    private static final int MAX_PLATFORM_THREADS = 100_000;

    private InboundOutboundTaskDemo() {
        throw new IllegalStateException("Permission Denied!");
    }

    static void main() {
        platformThreadDemo();
    }

    private static void platformThreadDemo() {
        for (int i = 0; i < MAX_PLATFORM_THREADS; i++) {
            int j = i;
            Thread thread = new Thread(() -> Task.ioIntensive(j));
            thread.start();
        }
    }
}
