package GPTPractice;

public class OddEven {
    public static void main(String[] args) {
        OddEvenPrinter printer =new OddEvenPrinter(10);
        Thread t1 =new Thread(printer::printOdd);
        Thread t2 =new Thread(printer::printEven);

        t1.start();
        t2.start();
    }
}
