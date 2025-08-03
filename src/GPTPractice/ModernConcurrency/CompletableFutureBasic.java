package GPTPractice.ModernConcurrency;
/*
 Part 3 – CompletableFuture: Write Clean, Non-Blocking Async Code
🚀 Why use CompletableFuture?
No need to block with .get()

Chain tasks using .thenApply(), .thenAccept(), .thenCombine(), etc.

Handle exceptions cleanly

Makes async pipelines elegant and readable
 */

import java.util.concurrent.CompletableFuture;

/*
🎯 Task:
Run an async task that returns a value

Chain a second task to modify the result

Print the final result
 */
public class CompletableFutureBasic {
    public static void main(String[] args) {
        CompletableFuture<String> future = CompletableFuture.supplyAsync(()->{
            System.out.println("Running Async Task in "+ Thread.currentThread().getName());
            return "Hello";
        }).thenApply(result->{
            System.out.println("Transforming result in "+ Thread.currentThread().getName());
            return result +"World";
        });
        future.thenAccept(finalResult->{
            System.out.println("Final Result: "+finalResult);
        });
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {

        }
        /*
        | Method          | What It Does                                |
| --------------- | ------------------------------------------- |
| `supplyAsync()` | Runs a Supplier in background               |
| `thenApply()`   | Transforms result                           |
| `thenAccept()`  | Consumes final result (no return)           |
| Async chain     | Runs tasks **without blocking** main thread |

         */
    }
}
