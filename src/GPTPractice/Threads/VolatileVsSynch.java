package GPTPractice.Threads;

public class VolatileVsSynch {
    static volatile boolean flag =false;

    public static void main(String[] args) {
        Thread writer = new Thread(()->{
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {

            }
            flag =true;
            System.out.println("Writer flag set = true");
        });

        Thread reader = new Thread(()->{
            while(!flag)
            {

            }
            System.out.println("Reader detected flag =true");
        });

        writer.start();
        reader.start();

        try {
            writer.join();
        } catch (InterruptedException e) {

        }

        try {
            reader.join();
        } catch (InterruptedException e) {

        }
    }
}

/*
| Tool            | Use Case                                       |
| --------------- | ---------------------------------------------- |
| `Semaphore`     | Limit concurrent access (e.g., DB connections) |
| `CyclicBarrier` | Wait for all threads to reach a checkpoint     |
| `ThreadLocal`   | Keep thread-specific data (e.g., user session) |

 */

/*
| Method        | Purpose                           | Called On                                        |
| ------------- | --------------------------------- | ------------------------------------------------ |
| `wait()`      | Releases lock and goes to waiting | Any object's monitor (must be in `synchronized`) |
| `notify()`    | Wakes one waiting thread          | Same object                                      |
| `notifyAll()` | Wakes all waiting threads         | Same object                                      |

 */
