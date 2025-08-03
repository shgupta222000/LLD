package JavaMaster.oops_basic.Inheritance;
//Simulate payment processors using interfaces.

interface Payable {
    void makePayment(double amount);

}

class CreditCardPayment implements Payable{


    @Override
    public void makePayment(double amount) {
        System.out.println("Paid 😂😂🤣" + amount + "vis credit card");
    }
}


public class PaymentInterface {

    public static void main(String[] args) {
        Payable payment = new CreditCardPayment();
        payment.makePayment(1500.00);
    }

}
