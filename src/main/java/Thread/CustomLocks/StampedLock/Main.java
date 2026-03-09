package Thread.CustomLocks.StampedLock;


import java.util.concurrent.locks.StampedLock;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        StampedLock lock = new StampedLock();
        SharedResource s1 = new SharedResource(lock);
        SharedResource s2 = new SharedResource(lock);
        SharedResource s3 = new SharedResource(lock);
        Thread t1= new Thread(s1::producer);
        Thread t2= new Thread(s2::producer);
        Thread t3= new Thread(s3::consume);
        t1.start();
        t2.start();
        Thread.sleep(4000);
        t3.start();
    }
}
