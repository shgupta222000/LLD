package GPTPractice.ModernConcurrency;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/*
 Practice Task: Fixed Thread Pool Executor
🎯 Objective:
Use a FixedThreadPool with 3 threads

Submit 10 print tasks

Each task prints:

Task number (1 to 10)

Name of thread executing it

Ensure proper shutdown() after all tasks are submitted
 */
public class Q1 {
    public static void main(String[] args) {
        ExecutorService executor = Executors.newFixedThreadPool(3);

        for(int i=1;i<=10;i++)
        {
            int taskID =i;
            executor.submit(()->{
                String threaName = Thread.currentThread().getName();
                System.out.println("Task "+ taskID + " is running on "+ threaName);
            });
        }
        executor.shutdown();

    }
}
