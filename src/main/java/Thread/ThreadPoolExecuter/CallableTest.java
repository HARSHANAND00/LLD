package Thread.ThreadPoolExecuter;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

public class CallableTest {
    public static void main( String [] args){
        ThreadPoolExecutor poolExecutor = new ThreadPoolExecutor(
                2,
                5,
                1,
                TimeUnit.MINUTES,
                new ArrayBlockingQueue<>(10),
                Executors.defaultThreadFactory(),
                new ThreadPoolExecutor.AbortPolicy()
        );
        //USECASE-1
        Future<?> futureObj = poolExecutor.submit(()->{
            System.out.println("trying out pool executor with runnable interface");
        });
        try{
            Object object =futureObj.get();
            if(object ==null)
                System.out.println("The return type of runnable interface is void so it has returned null");
        }
        catch (Exception e){
            System.out.println(e);
        }

        //USECASE-2
        List<Integer> arr= new ArrayList<>();
        Future<List<Integer>> futureObj1 = poolExecutor.submit(()->{
            arr.add(10);
            System.out.println("trying out the pool executor with runnable interface and passed return type");
        },arr);

        try{
            List<Integer> ans  =futureObj1.get();
            System.out.println("The added value is "+ans.get(0));
        }
        catch (Exception e){
            System.out.println(e);
        }
        //USECASE-3
        Future<List<Integer>> futureObj2 = poolExecutor.submit(()->{
            arr.add(99);
            System.out.println("trying out the pool executor with callable interface");
            return arr;
        });

        try{
            List<Integer> ans  =futureObj2.get();
            System.out.println("The added value is "+ans.get(1));
        }
        catch (Exception e){
            System.out.println(e);
        }
    }
}
