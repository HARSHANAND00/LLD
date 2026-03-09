package Thread.CustomLocks.Semaphore;

import java.util.concurrent.Semaphore;
import java.util.concurrent.locks.ReentrantLock;

public class Main {
    public static void main(String[] args){
        Semaphore lock = new Semaphore(2);
        SharedResource s1 = new SharedResource(lock);
        SharedResource s2 = new SharedResource(lock);
        SharedResource s3 = new SharedResource(lock);
        SharedResource s4 = new SharedResource(lock);
        Thread t1= new Thread(s1::producer);
        Thread t2= new Thread(s2::producer);
        Thread t3= new Thread(s3::producer);
        Thread t4= new Thread(s4::producer);
        t1.start();
        t2.start();
        t3.start();
        t4.start();
    }
}
