package GPTPractice;

public class OddEvenPrinter {
    private final int limit ;
    private int number =1;
    private final Object lock = new Object();
    public OddEvenPrinter(int limit) {
        this.limit = limit;
    }
    public void printOdd()  {
        while(number<=limit)
        {
            synchronized (lock)
            {
                if(number%2==1)
                {
                    System.out.println("Odd Thread :"+ number++);
                    lock.notify();
                }
                else {
                    try {
                        lock.wait();
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }

            }
        }
    }
    public void printEven()  {
        while(number<=limit)
        {
            synchronized (lock)
            {
                if(number%2==0)
                {
                    System.out.println("Even Thread :"+ number ++);
                    lock.notify();
                }
                else
                {
                    try {
                        lock.wait();
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        }
    }

    
}
