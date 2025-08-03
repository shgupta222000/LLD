package GPTPractice.Threads;
//Practice 2: Create 3 Runnable threads running in parallel

class MyTask implements Runnable{
    private String taskName;

    public MyTask(String taskName) {
        this.taskName = taskName;
    }

    public void run() {
        System.out.println("Running: "+taskName+ " on "+ Thread.currentThread().getName());
    }
}
public class Q2 {
    public static void main(String[] args) {
        Thread t1 = new Thread(new MyTask("Task-1"));
        Thread t2 = new Thread(new MyTask("Task-2"));
        Thread t3 = new Thread(new MyTask("Task-3"));

        t1.start();
        t2.start();
        t3.start();
    }
}
