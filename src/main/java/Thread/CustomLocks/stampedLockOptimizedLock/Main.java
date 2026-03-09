package Thread.CustomLocks.stampedLockOptimizedLock;


import java.util.concurrent.locks.StampedLock;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        StampedLock lock = new StampedLock();
        SharedResource s1 = new SharedResource(lock);
        SharedResource s2 = new SharedResource(lock);
        Thread t1= new Thread(s1::producer);
        Thread t2= new Thread(s2::consume);
        t1.start();
        t2.start();
    }
}