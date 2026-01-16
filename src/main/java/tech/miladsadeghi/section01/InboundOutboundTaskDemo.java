package main.java.tech.miladsadeghi.section01;

import java.util.concurrent.CountDownLatch;

public class InboundOutboundTaskDemo {

    private static final int MAX_PLATFORM_THREADS = 10;

    private InboundOutboundTaskDemo() {
        throw new IllegalStateException("Permission Denied!");
    }

    static void main() throws InterruptedException {
        platformThreadDemo4();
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

    private static void platformThreadDemo4() throws InterruptedException {
        CountDownLatch latch = new CountDownLatch(MAX_PLATFORM_THREADS);
        Thread.Builder.OfPlatform builder = Thread.ofPlatform().daemon().name("DaemonThLatch", 1);
        for (int i = 0; i < MAX_PLATFORM_THREADS; i++) {
            int j = i;
            Thread thread = builder.unstarted(() -> {
                Task.ioIntensive(j);
                latch.countDown();
            });
            thread.start();
        }
        latch.await();
    }
}
