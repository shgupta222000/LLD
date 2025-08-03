package GPTPractice.ModernConcurrency;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/*
🔰 Preface: Why Use Executor Framework?
Manually managing threads with new Thread():

❌ Is error-prone

❌ Hard to scale

❌ Wastes resources

Instead, use:

🔁 Thread pools via ExecutorService

🔄 Return values via Callable + Future

🔮 Async pipelines via CompletableFuture

⚡ Parallel recursive tasks with ForkJoinPool
 */
public class ExecuterService {
    public static void main(String[] args) {
        ExecutorService executor = Executors.newFixedThreadPool(3);

        Runnable task = ()->{
            System.out.println(Thread.currentThread().getName()+" is running a task");
        };

        for(int i=1;i<=5;i++)
        {
            executor.submit(task);
        }
        executor.shutdown();
    }
/*
| Method                                | Description                        |
| ------------------------------------- | ---------------------------------- |
| `Executors.newFixedThreadPool(n)`     | Fixed number of threads            |
| `Executors.newCachedThreadPool()`     | Dynamic size, for many short tasks |
| `Executors.newSingleThreadExecutor()` | Only one thread                    |
| `Executors.newScheduledThreadPool()`  | For delayed or repeated tasks      |

 */

}
