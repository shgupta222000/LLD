package GPTPractice.ModernConcurrency;
/*
This is where Java parallel computing shines — used in:

Large data processing

Parallel recursion (e.g., Merge Sort, Matrix Ops)

Stream .parallel()

🔰 What is ForkJoinPool?
A special thread pool designed for splitting big tasks into subtasks → process in parallel → then join results.

It uses a work-stealing algorithm — threads that finish early "steal" work from others.

🔧 API Overview
| Component          | Purpose                              |
| ------------------ | ------------------------------------ |
| `ForkJoinPool`     | Executor that runs parallel subtasks |
| `RecursiveTask<V>` | For tasks that return a value        |
| `RecursiveAction`  | For tasks that return nothing        |
| `.fork()`          | Submits subtask                      |
| `.join()`          | Waits and gets subtask result        |


🧠 Example: Parallel Sum using RecursiveTask

 */
//🔸 Problem: Sum of a large array using Fork/Join
import java.util.concurrent.*;
class SumTask extends RecursiveTask<Long> {
    private static final int THRESHOLD = 500;
    private int[] arr;
    private int start, end;

    public SumTask(int[] arr, int start, int end) {
        this.arr = arr;
        this.start = start;
        this.end = end;
    }

    @Override
    protected Long compute() {
        if (end - start <= THRESHOLD) {
            long sum = 0;
            for (int i = start; i < end; i++) {
                sum += arr[i];
            }
            return sum;
        } else {
            int mid = (start + end) / 2;
            SumTask left = new SumTask(arr, start, mid);
            SumTask right = new SumTask(arr, mid, end);

            left.fork();                  // async
            long rightResult = right.compute();  // compute current
            long leftResult = left.join();       // wait for forked
            return leftResult + rightResult;
        }
    }
}
public class ForkJoin {
    public static void main(String[] args) {
        int[] nums = new int[10_000];
        for (int i = 0; i < nums.length; i++) nums[i] = i + 1;

        ForkJoinPool pool = new ForkJoinPool();
        SumTask task = new SumTask(nums, 0, nums.length);

        long result = pool.invoke(task);
        System.out.println("Parallel sum: " + result);
    }
}
/*
🔥 Key Benefits:
Efficient use of cores (multi-core CPUs)

Perfect for recursive divide-and-conquer algorithms

Better than manually splitting work

| Use Case            | Suitable?                         |
| ------------------- | --------------------------------- |
| Big recursive tasks | ✅ Yes                             |
| I/O-bound tasks     | ❌ No (use async)                  |
| Parallel array ops  | ✅ Yes                             |
| API calls           | ❌ Use `CompletableFuture` instead |

 */