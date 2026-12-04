abstract class Payment {
    abstract void pay();
}
class CreditCardPayment extends Payment {

    @Override
    void pay() {
        System.out.println("Credit Card Payment");
    }
}

class UPIPayment extends Payment {

    @Override
    void pay() {
        System.out.println("UPI Payment");
    }
}
class WalletPayment extends Payment {

    @Override
    void pay() {
        System.out.println("Wallet Payment");
    }
}

public class Pays{

    public static void main(String[] args) {

        Payment p;

        p = new CreditCardPayment();
        p.pay();

        p = new UPIPayment();
        p.pay();

        p = new WalletPayment();
        p.pay();
    }
}