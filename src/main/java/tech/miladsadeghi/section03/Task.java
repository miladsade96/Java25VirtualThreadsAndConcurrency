package main.java.tech.miladsadeghi.section03;

public class Task {

    private Task() {
        throw new IllegalStateException("It can not be instantiated!");
    }

    public static long findFib(long input) {
        System.out.println("Input is: " + input);
        if (input < 2) return input;
        return findFib(input - 1) + findFib(input - 2);
    }
}
