package Thread.CustomLocks.StampedLock;


import java.util.concurrent.locks.StampedLock;

class SharedResource {
    boolean isAvailable = false;
    private final StampedLock lock;

    SharedResource(StampedLock lock){
        this.lock=lock;
    }

    public void producer(){
        long stamp=lock.readLock();
        try{
            isAvailable=true;
            System.out.println("lock acquired by thread "+Thread.currentThread().getName());
            Thread.sleep(4000);
        }
        catch (Exception e){
            System.out.println(e);
        }
        finally {
            lock.unlockRead(stamp);
            System.out.println("lock released by thread "+Thread.currentThread().getName());
        }
    }

    public void consume(){
        long stamp=lock.writeLock();
        try{
            isAvailable=false;
            System.out.println("lock acquired by thread "+Thread.currentThread().getName());
            Thread.sleep(8000);
        }
        catch (Exception e){
            System.out.println(e);
        }
        finally {
            System.out.println("lock released by thread "+Thread.currentThread().getName());
            lock.unlockWrite(stamp);
        }
    }
}
