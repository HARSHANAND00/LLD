package Thread.CustomLocks.Semaphore;


import java.util.concurrent.Semaphore;
import java.util.concurrent.locks.ReentrantLock;

class SharedResource {
    boolean isAvailable = false;
    private final Semaphore lock;

    SharedResource(Semaphore lock){
        this.lock=lock;
    }

    public void producer(){
        try{
            lock.acquire();
            isAvailable=true;
            System.out.println("lock acquired by thread "+Thread.currentThread().getName());
            Thread.sleep(4000);
        }
        catch (Exception e){
            System.out.println(e);
        }
        finally {
            System.out.println("lock released by thread "+Thread.currentThread().getName());
            lock.release();
        }
    }
}
