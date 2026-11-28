/*
interface Payment {
    void pay();
}

class GooglePay implements Payment {

    @Override
    public void pay() {
        System.out.println("Payment using Google Pay");
    }
}

public class PaymentGateWay {
    public static void main(String[] args) {

        Payment p = new GooglePay();

        p.pay();
    }
}

*/
abstract class  Payment{
    abstract void pay();
}

class GooglePay extends Payment{
    @Override 
    void pay(){
        System.out.println("Payment using GooglePay gateway.");
    }
}

public class PaymentGateWay{
    public static void main(String[] args) {
        Payment glepay = new GooglePay();
        glepay.pay();
    }
}