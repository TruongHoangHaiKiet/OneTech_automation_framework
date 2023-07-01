package singletonPattern;

public class Test {
    public static void main(String[] args) {
        Thread t1 = new Thread(() -> GlobalConstants.getGlobalInstance());
        Thread t2 = new Thread(() -> GlobalConstants.getGlobalInstance());
        Thread t3 = new Thread(() -> GlobalConstants.getGlobalInstance());

        t1.start();
        t2.start();
        t3.start();
    }
}
