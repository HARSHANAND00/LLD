package Thread.ThreadPoolExecuter;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

class ThreadPoolExecuter {
    public static void main(String[] args) {

        ThreadPoolExecutor poolExecutor = new ThreadPoolExecutor(
                2,
                5,
                1,
                TimeUnit.MINUTES,
                new ArrayBlockingQueue<>(10),
                new ThreadPoolExecutor.CallerRunsPolicy() // ← FIX: handles rejected tasks
        );

        for(int i = 0; i < 25; i++){
            int taskId = i;
            poolExecutor.submit(() -> {
                try{
                    System.out.println("Task " + taskId + " executed by: " + Thread.currentThread().getName());
                    Thread.sleep(3000);
                } catch (Exception ignored) {}
            });
        }

        poolExecutor.shutdown();

        try {
            if (!poolExecutor.awaitTermination(5, TimeUnit.MINUTES)) {
                poolExecutor.shutdownNow();
            }
        } catch (InterruptedException e) {
            poolExecutor.shutdownNow();
        }

        System.out.println("All tasks finished.");
    }
}
