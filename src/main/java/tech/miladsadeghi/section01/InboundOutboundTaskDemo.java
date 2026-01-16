package main.java.tech.miladsadeghi.section01;

public class InboundOutboundTaskDemo {

    private static final int MAX_PLATFORM_THREADS = 10;

    private InboundOutboundTaskDemo() {
        throw new IllegalStateException("Permission Denied!");
    }

    static void main() {
        platformThreadDemo3();
    }

    private static void platformThreadDemo1() {
        for (int i = 0; i < MAX_PLATFORM_THREADS; i++) {
            int j = i;
            Thread thread = new Thread(() -> Task.ioIntensive(j));
            thread.start();
        }
    }

    private static void platformThreadDemo2() {
        Thread.Builder.OfPlatform builder = Thread.ofPlatform().name("Th", 1);
        for (int i = 0; i < MAX_PLATFORM_THREADS; i++) {
            int j = i;
            Thread thread = builder.unstarted(() -> Task.ioIntensive(j));
            thread.start();
        }
    }

    private static void platformThreadDemo3() {
        Thread.Builder.OfPlatform builder = Thread.ofPlatform().daemon().name("DaemonTh", 1);
        for (int i = 0; i < MAX_PLATFORM_THREADS; i++) {
            int j = i;
            Thread thread = builder.unstarted(() -> Task.ioIntensive(j));
            thread.start();
        }
    }
}
