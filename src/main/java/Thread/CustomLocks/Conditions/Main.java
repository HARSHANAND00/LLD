package Thread.CustomLocks.Conditions;

import java.util.concurrent.locks.ReentrantLock;

public class Main {
    public static void main(String[] args) {

        ReentrantLock lock = new ReentrantLock();
        SharedResource resource = new SharedResource(lock);

        Thread p1 = new Thread(resource::producer, "Producer-1");
        Thread p2 = new Thread(resource::producer, "Producer-2");
        Thread c1 = new Thread(resource::consume, "Consumer-1");
        Thread c2 = new Thread(resource::consume, "Consumer-2");

        p1.start();
        c1.start();
        p2.start();
        c2.start();
    }
}