package Thread.ThreadPoolExecuter;
import java.util.concurrent.*;

public class FutureTest {
    public static void main(String [] args){
        ThreadPoolExecutor poolExecutor = new ThreadPoolExecutor(
                2,
                5,
                1,
                TimeUnit.MINUTES,
                new ArrayBlockingQueue<>(10),
                Executors.defaultThreadFactory(),
                new ThreadPoolExecutor.AbortPolicy()
        );
        Future<?> futureObj = poolExecutor.submit(()->{

            try {
                System.out.println("called the pool Executer");
                Thread.sleep(8000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });

        try{
            futureObj.get(2, TimeUnit.SECONDS);
        }
        catch(Exception e){
            System.out.println(e);
        }
        System.out.println("isDone=" + futureObj.isDone() + ", isCancelled=" + futureObj.isCancelled());
        try{
            futureObj.get();
            System.out.println("did the job completed " + futureObj.isDone());
        }
        catch(Exception e){
            System.out.println(e);
        }
    }
}
