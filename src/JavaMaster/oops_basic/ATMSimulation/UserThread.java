package JavaMaster.oops_basic.ATMSimulation;

public class UserThread extends Thread{
    private final BankAccount account;
    private final String user;
    private final int amount;

    public UserThread(BankAccount account, String user, int amount){
        this.account=account;
        this.user=user;
        this.amount=amount;
    }

    @Override
    public void run(){
        account.withdraw(user,amount);
    }
}
