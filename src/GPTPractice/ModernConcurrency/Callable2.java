package GPTPractice.ModernConcurrency;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

/*
🎯 Objective:
Use a FixedThreadPool of 3 threads

Submit 5 Callable tasks, each returning:

"Result from Task-X" (where X = task number)
Collect all Futures

Use .get() to retrieve and print the results
 */
public class Callable2 {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        ExecutorService executor = Executors.newFixedThreadPool(3);
        List<Future<String>> result = new ArrayList<>();
        for (int i = 1; i <= 5; i++) {
            int taskID=i;
            Callable<String> task = () -> {
                Thread.sleep(500);
                return "Result from task- " + taskID;
            };
            Future<String> future = executor.submit(task);
            result.add(future);
        }
        for(Future<String>future :result)
        {
            System.out.println(future.get());
        }
        executor.shutdown();
    }
}
/*
| Concept       | Why it Matters                         |
| ------------- | -------------------------------------- |
| `Callable<T>` | Allows returning values from tasks     |
| `Future<T>`   | Represents pending result              |
| `submit()`    | Submits task and returns `Future`      |
| `get()`       | Retrieves result (blocks if not ready) |


 */
