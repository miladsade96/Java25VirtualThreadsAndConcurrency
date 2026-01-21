package main.java.tech.miladsadeghi.section03;

public class CPUTaskDemo {

    private CPUTaskDemo() {
        throw new IllegalStateException("It can not be instantiated!");
    }

    static void main() {
        System.out.println(Task.findFib(10));
    }
}
