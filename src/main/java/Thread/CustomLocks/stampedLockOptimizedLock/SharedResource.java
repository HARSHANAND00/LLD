package Thread.CustomLocks.stampedLockOptimizedLock;

import java.util.concurrent.locks.StampedLock;

class SharedResource {
    int a =10;
    private final StampedLock lock;

    SharedResource(StampedLock lock){
        this.lock=lock;
    }

    public void producer(){
        long stamp=lock.tryOptimisticRead();
        try{
            System.out.println("taken optimistic lock");
            a=11;
            Thread.sleep(4000);
            if(lock.validate(stamp)){
                System.out.println("updated a validated successfully");
            }
            else {
                System.out.println("rollback");
                a = 10;
            }
        }
        catch (Exception e){
            System.out.println(e);
        }
    }

    public void consume(){
        long stamp=lock.writeLock();
        try{
            a=9;
            System.out.println("write lock acquired by thread "+Thread.currentThread().getName());
        }
        catch (Exception e){
            System.out.println(e);
        }
        finally {
            System.out.println("write lock released by thread "+Thread.currentThread().getName());
            lock.unlockWrite(stamp);
        }
    }
}
