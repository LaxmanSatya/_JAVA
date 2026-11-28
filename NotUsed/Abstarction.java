
abstract class Payment{
    /// here this hide implement details this method implement there code in another class
    //  but same name when this object call that implement called this works like a abstrat layer(middle method)
    abstract void pay();
}

class PhonePay extends Payment{
    @Override
    void pay(){
        System.out.println("Connecting to bank...");
        System.out.println("Verifying account...");
        System.out.println("Processing Payment...");
        System.out.println("Payment successful.");
    }
}


public class Abstarction {
    public static void main(String[] args) {
        Payment p = new PhonePay(); /// calling parent obj method child obj respone because abstraction.

        p.pay();
    }
}
