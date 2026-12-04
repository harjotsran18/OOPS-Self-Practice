// interface Payment {
//     void pay();
// }

// interface Invoice {
//     void generateInvoice();
// }

// interface Notification {
//     void sendNotification();
// }

// class Credit implements Payment, Invoice, Notification {

//     @Override
//     public void pay() {
//         System.out.println("Credit Card Payment");
//     }

//     @Override
//     public void generateInvoice() {
//         System.out.println("Credit Card Invoice Generated");
//     }

//     @Override
//     public void sendNotification() {
//         System.out.println("Credit Card Payment Notification Sent");
//     }
// }

// class UPI implements Payment, Invoice, Notification {

//     @Override
//     public void pay() {
//         System.out.println("UPI Payment");
//     }

//     @Override
//     public void generateInvoice() {
//         System.out.println("UPI Invoice Generated");
//     }

//     @Override
//     public void sendNotification() {
//         System.out.println("UPI Payment Notification Sent");
//     }
// }

// class Wallet implements Payment, Invoice, Notification {

//     @Override
//     public void pay() {
//         System.out.println("Wallet Payment");
//     }

//     @Override
//     public void generateInvoice() {
//         System.out.println("Wallet Invoice Generated");
//     }

//     @Override
//     public void sendNotification() {
//         System.out.println("Wallet Payment Notification Sent");
//     }
// }

// public class main3 {

//     public static void main(String[] args) {

//         Credit credit = new Credit();
//         credit.pay();
//         credit.generateInvoice();
//         credit.sendNotification();

//         System.out.println();

//         UPI upi = new UPI();
//         upi.pay();
//         upi.generateInvoice();
//         upi.sendNotification();

//         System.out.println();

//         Wallet wallet = new Wallet();
//         wallet.pay();
//         wallet.generateInvoice();
//         wallet.sendNotification();
//     }
// }



// interface smart{
//     void on();
//     void off();
// }
// class fan implements smart{
//     @override
//     public void on(){
//         System.out.println("Fan on");
//     }
//     @override
//     public void off(){
//         System.out.println("Fan off");
//     }
// }
// class AC implements smart{
//     @override
//     public void on(){
//         System.out.println("AC on");
//     }
//     @override
//     public void off(){
//         System.out.println("AC off");
//     }
// }
// class light implements smart{
//     @override
//     public void on(){
//         System.out.println("Light on");
//     }
//     @override
//     public void off(){
//         System.out.println("Light off");
//     }
// }
// public class main3{
//     public static void main(String[] args){
//         smart s;

//         s = new fan();
//         s.on();
//         s.off();

//         s = new AC();
//         s.on();
//         s.off();

//         s = new light();
//         s.on();
//         s.off();
//     }
// }

// interface Payment {
//     void pay();
// }

// interface Cashback {
//     void cashback();
// }

// class UPIPayment implements Payment, Cashback {

//     @Override
//     public void pay() {
//         System.out.println("UPI Payment");
//     }

//     @Override
//     public void cashback() {
//         System.out.println("UPI Cashback");
//     }
// }

// class CreditCardPayment implements Payment, Cashback {

//     @Override
//     public void pay() {
//         System.out.println("Credit Card Payment");
//     }

//     @Override
//     public void cashback() {
//         System.out.println("Credit Card Cashback");
//     }
// }

// class NetBankingPayment implements Payment {

//     @Override
//     public void pay() {
//         System.out.println("Net Banking Payment");
//     }
// }

// public class main3 {

//     public static void main(String[] args) {

//         Payment p;

//         p = new UPIPayment();
//         p.pay();

//         p = new CreditCardPayment();
//         p.pay();

//         p = new NetBankingPayment();
//         p.pay();
//     }
// }




interface ride{
    void start();
    void end();
}
interface share{
    void shareride();
}
class bike implements ride{
    @Override
    public void start(){
        System.out.println("Bike start");
    }
    @Override
    public void end(){
        System.out.println("Bike end");
    }
}
class car implements ride,share{
    @Override
    public void start(){
        System.out.println("car start");
    }
    @Override
    public void end(){
        System.out.println("car end");
    }
    @Override
    public void shareride(){
        System.out.println("Car share");
    }
}
class auto implements ride,share{
    @Override
    public void start(){
        System.out.println("auto start");
    }
    @Override
    public void end(){
        System.out.println("auro end");
    }
     @Override
    public void shareride(){
        System.out.println("Auto share");
    }
}
public class main3{
    public static void main(String[] args){
        ride r;
        share s;
        r = new bike();
        r.start();
        r.end();

        r = new car();
        s=  (share) new car();
        r.start();
        r.end();
        s.shareride();
    }
}