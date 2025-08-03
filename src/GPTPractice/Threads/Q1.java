package GPTPractice.Threads;
//✅ Practice 1: Extend Thread and print 1–5 with sleep()
class MyThread extends Thread{
    @Override
    public void run() {
        for(int i=1;i<=5;i++)
        {
            System.out.println("Thread : "+ i+"-"+Thread.currentThread() .getName());
            try{
                Thread.sleep(500);
            }catch (InterruptedException e)
            {
                e.printStackTrace();
            }
        }

    }
}
public class Q1 {
    public static void main(String[] args) {
        MyThread t= new MyThread();
        t.start();
    }
}
