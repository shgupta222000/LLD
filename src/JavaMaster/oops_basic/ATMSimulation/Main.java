package JavaMaster.oops_basic.ATMSimulation;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        BankAccount sharedAccount = new BankAccount();

        UserThread u1 = new UserThread(sharedAccount, "Alice", 700);
        UserThread u2 = new UserThread(sharedAccount, "Bob", 500);
        UserThread u3 = new UserThread(sharedAccount, "Charlie", 300);

        u1.start();
        u2.start();
        u3.start();

        u1.join();
        u2.join();
        u3.join();

        System.out.println("Final Balance: $" + sharedAccount.getBalance());

    }
}
