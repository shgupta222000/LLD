package JavaMaster.oops_basic.Threads;

class SharedBuffer{
    private int data;
    private boolean hasData =false;

    public synchronized void produce(int value)throws InterruptedException{
        while(hasData){
            wait();
        }
        data =value;
        hasData=true;
        System.out.println("Produced : "+value);
        notify();

    }

    public synchronized void consume() throws InterruptedException{
        while(!hasData)wait();
        System.out.println("Consumed : "+data);
        hasData =false;
        notify();
    }
}

public class ProducerConsumer {
    public static void main(String[] args) {
        SharedBuffer buffer =new SharedBuffer();
        Thread producer =new Thread(()->{
            try{
                for(int i=1;i<=5;i++)
                {
                    buffer.produce(i);
                    Thread.sleep(500);
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });

        Thread consumer =new Thread(()->{
            try{
                for(int i=1;i<=5;i++)
                {
                    buffer.consume();
                    Thread.sleep(500);
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });

        producer.start();
        consumer.start();
    }
}
