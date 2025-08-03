package GPTPractice.ModernConcurrency;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/*
🔰 Problem Statement
Simulate a backend flow:

Fetch user data

Fetch order data in parallel

Combine both results

Handle failures gracefully
 */
public class CompletableFutureChainedDemo {
    public static void main(String[] args) {
        ExecutorService executor = Executors.newFixedThreadPool(3);
        //Step 1 fetch user;
        CompletableFuture<String> userFuture = CompletableFuture.supplyAsync(()->{
            simulateDelay("Fetching User");
            return "User123";
        },executor);

        //// Step 2: Fetch orders
        CompletableFuture<String> ordersFuture = CompletableFuture.supplyAsync(() -> {
            simulateDelay("Fetching orders");
            if (Math.random() > 0.7) throw new RuntimeException("Order system down!");
            return "Order456";
        },executor);
        // Step 3: Combine both
        CompletableFuture<String> combined = userFuture
                .thenCombine(ordersFuture, (user, order) -> {
                    return "Combined result → " + user + " & " + order;
                })
                .exceptionally(ex -> {
                    return "Something went wrong: " + ex.getMessage();
                });

        // Step 4: Final action
        combined.thenAccept(result -> {
            System.out.println("✅ Final output: " + result);
        });

        // Wait so main doesn't exit
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {}
        executor.shutdown();
    }
    private static void simulateDelay(String msg) {
        System.out.println("⏳ " + msg + " in " + Thread.currentThread().getName());
        try { Thread.sleep(700); } catch (InterruptedException e) {}
    }
}
/*
| Concept            | Use                                   |
| ------------------ | ------------------------------------- |
| `.supplyAsync()`   | Run async supplier                    |
| `.thenCombine()`   | Combine result of 2 futures           |
| `.exceptionally()` | Gracefully handle failures            |
| `.thenAccept()`    | Final action                          |
| `ExecutorService`  | Custom thread pool for better control |

 */
