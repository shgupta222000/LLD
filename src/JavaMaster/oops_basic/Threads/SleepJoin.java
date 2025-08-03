package JavaMaster.oops_basic.Threads;

public class SleepJoin {
    public static void main(String[] args) {
        Thread t = new Thread(()->{
            try{
                Thread.sleep(1000);
                System.out.println("Thread Completed.");

            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });
        t.start();
        try{
            t.join();
        }catch (InterruptedException e)
        {
            e.printStackTrace();
        }
        System.out.println("Main thread finished");
    }
}
