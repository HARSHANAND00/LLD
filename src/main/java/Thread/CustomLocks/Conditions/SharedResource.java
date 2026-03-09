package Thread.CustomLocks.Conditions;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

class SharedResource {
    private boolean isAvailable = false;
    private final ReentrantLock lock;
    private final Condition condition;

    SharedResource(ReentrantLock lock){
        this.lock = lock;
        this.condition = lock.newCondition();
    }

    public void producer(){
        try{
            lock.lock();
            System.out.println("Producer thread " + Thread.currentThread().getName() + " acquired lock");

            while(isAvailable){   // must use while
                condition.await();
            }
            isAvailable = true;
            System.out.println("Produced item by " + Thread.currentThread().getName());
            Thread.sleep(2000);

            condition.signalAll();
        }
        catch (Exception e){
            System.out.println(e);
        }
        finally {
            lock.unlock();
            System.out.println("Producer thread " + Thread.currentThread().getName() + " released lock");
        }
    }

    public void consume(){
        try{
            lock.lock();
            System.out.println("Consumer thread " + Thread.currentThread().getName() + " acquired lock");

            while(!isAvailable){   // must use while
                condition.await();
            }
            isAvailable = false;
            System.out.println("Consumed item by " + Thread.currentThread().getName());
            Thread.sleep(2000);

            condition.signalAll();
        }
        catch (Exception e){
            System.out.println(e);
        }
        finally {
            lock.unlock();
            System.out.println("Consumer thread " + Thread.currentThread().getName() + " released lock");
        }
    }
}
