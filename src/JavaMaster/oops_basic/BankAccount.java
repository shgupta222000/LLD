package JavaMaster.oops_basic;

//Task: Create a BankAccount class with private fields: accountNumber, balance.
//
//        Add deposit(), withdraw(), and getBalance() methods.
//
//Use getters and setters safely.
public class BankAccount {

    private String accountNumber;
    private int balance;

    public BankAccount(String accountNumber,int balance)
    {
        this.accountNumber=accountNumber;
        if(balance>0) {
            this.balance = balance;
        }
        else
        {
            this.balance=0;
        }
    }

    public void deposit(String accountNumber,int val)
    {
        if(val>0)
        {
            balance+=val;
            System.out.println("Deposited:"+val);
        }
        else
        {
            System.out.println("Invalid Deposit amount");
        }

    }
    public void withdraw(int val)
    {
        if(val>0&& val<=balance)
        {
            balance-=val;
            System.out.println("withdraw success:"+val);
        }
        else {
            System.out.println("insuffisent fund");
        }
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public int getBalance() {
        return balance;
    }

    public void setBalance(int balance) {
        this.balance = balance;
    }

    public static void main(String[] args) {
        BankAccount b1=new BankAccount("10",500);
        System.out.println("account no:"+b1.getAccountNumber());
        System.out.println("balance:"+b1.getBalance());

        b1.deposit("10",500);
        b1.withdraw(400);
        b1.withdraw(300);
        System.out.println("finalbalance"+b1.getBalance());


    }

}
