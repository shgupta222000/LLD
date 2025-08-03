package GPTPractice.Threads;
//✅ Practice: Producer-Consumer using wait/notify

class SharedQueue{
    private int value;
    private boolean available =false;

    public synchronized void produce(int data) throws InterruptedException {
        while(available)
        {
            wait();
        }
        this.value= data;
        available =true;
        System.out.println("Produced  :"+ value);
        notify();
    }

    public synchronized int consume(int data) throws InterruptedException{
        while(!available)
        {
            wait();
        }
        available=false;
        System.out.println("Consumed :" +value);
        notify();
        return value;
    }
}

class Producer implements Runnable{
    private SharedQueue queue;
    public Producer(SharedQueue q)
    {
        this.queue=q;
    }
    public void run()
    {
        for(int i=1;i<=5;i++)
        {
            try{
                queue.produce(i);
                Thread.sleep(500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

class Consumer implements Runnable{
    private SharedQueue queue;

    public Consumer(SharedQueue q)
    {
        this.queue=q;
    }
    public void run()
    {
        for(int i=1;i<=5;i++)
        {
            try {
                queue.consume(i);
                Thread.sleep(500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

}
public class ProducerConsumer {
    public static void main(String[] args) {
        SharedQueue queue = new SharedQueue();

        Thread producer = new Thread(new Producer(queue));
        Thread consumer = new Thread(new Consumer(queue));

        producer.start();
        consumer.start();
    }
}
/*
wait() and notify() must be called inside synchronized block

wait() releases the lock, while Thread.sleep() does not

Always use while instead of if to re-check conditions after waking
 */