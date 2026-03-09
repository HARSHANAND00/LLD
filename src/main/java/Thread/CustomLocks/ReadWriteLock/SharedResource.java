package Thread.CustomLocks.ReadWriteLock;


import java.util.concurrent.locks.ReadWriteLock;

class SharedResource {
    boolean isAvailable = false;
    private final ReadWriteLock lock;

    SharedResource(ReadWriteLock lock){
        this.lock=lock;
    }

    public void producer(){
        try{
            lock.readLock().lock();
            isAvailable=true;
            System.out.println("lock acquired by thread "+Thread.currentThread().getName());
            Thread.sleep(4000);
        }
        catch (Exception e){
            System.out.println(e);
        }
        finally {
            lock.readLock().unlock();
            System.out.println("lock released by thread "+Thread.currentThread().getName());
        }
    }

    public void consume(){
        try{
            lock.writeLock().lock();
            isAvailable=false;
            System.out.println("lock acquired by thread "+Thread.currentThread().getName());
            Thread.sleep(8000);
        }
        catch (Exception e){
            System.out.println(e);
        }
        finally {
            lock.writeLock().unlock();
            System.out.println("lock released by thread "+Thread.currentThread().getName());
        }
    }
}
