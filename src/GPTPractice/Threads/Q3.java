package GPTPractice.Threads;
//✅ Practice 4: Show difference between User and Daemon Thread
public class Q3 {

    public static void main(String[] args) {
        Thread deamon = new Thread(()->{
            while(true)
            {
                System.out.println("Daemon thread running...");

                try{
                    Thread.sleep(300);
                } catch (InterruptedException e) {

                }
            }
        });

        deamon.setDaemon(true);
        deamon.start();

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("main threads ends.");
    }
}
/*
🔁 Summary of What You Just Practiced
Task	Concepts
Thread with sleep	Thread, run(), sleep()
Runnable tasks	Runnable, multiple threads
Thread join	Waiting for another thread
Daemon thread	Background thread that dies with main
 */