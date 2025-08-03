package GPTPractice.ModernConcurrency;

import java.util.concurrent.*;

public class CallabaleAndFuture {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        ExecutorService executor = Executors.newSingleThreadExecutor();

        Callable<Integer> task = ()->{
            int num =5;
            return num*num;
        };

        Future<Integer> future = executor.submit(task);
        System.out.println("Doing Something else");

        Integer result = future.get();//block untill ressult is available
//future.get() blocks!
//You can use future.isDone() or future.get(timeout) to avoid waiting forever.
        System.out.println("Result: "+ result);

        executor.shutdown();
    }
}
