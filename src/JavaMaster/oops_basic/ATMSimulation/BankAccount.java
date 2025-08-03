package JavaMaster.oops_basic.ATMSimulation;

public class BankAccount {
    private int balance =2000;

    public synchronized boolean withdraw(String user, int amount){
        if(amount<=balance)
        {
            System.out.println(user + "is trying to withdraw $"+amount);
            try{Thread.sleep(500);} catch (InterruptedException ignored) {}
            balance-=amount;
            System.out.println(user + "Completed Withdrawl. Remaining: $"+balance);
            return true;
        }
        else {
            System.out.println(user + "failed to withdraw $ "+amount + "Insufficent balance");
            return false;
        }
    }
    public int getBalance() {
        return balance;
    }
}
