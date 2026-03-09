package Thread.CustomLocks.ReadWriteLock;


import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class Main {
    public static void main(String[] args){
        ReadWriteLock lock = new ReentrantReadWriteLock();
        SharedResource s1 = new SharedResource(lock);
        SharedResource s2 = new SharedResource(lock);
        SharedResource s3 = new SharedResource(lock);
        Thread t1= new Thread(s1::producer);
        Thread t2= new Thread(s2::producer);
        Thread t3= new Thread(s3::consume);
        t1.start();
        t2.start();
        t3.start();
    }
}

