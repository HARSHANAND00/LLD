package Thread.CustomLocks.ReentrantLock;

import java.util.concurrent.locks.ReentrantLock;

class SharedResource {
    boolean isAvailable = false;
    private final ReentrantLock lock;

    SharedResource(ReentrantLock lock){
        this.lock=lock;
    }

    public void producer(){
        try{
            lock.lock();
            isAvailable=true;
            System.out.println("lock acquired by thread "+Thread.currentThread().threadId());
            Thread.sleep(4000);
        }
        catch (Exception e){
            System.out.println(e);
        }
        finally {
            lock.unlock();
            System.out.println("lock released by thread "+Thread.currentThread().threadId());
        }
    }
}
