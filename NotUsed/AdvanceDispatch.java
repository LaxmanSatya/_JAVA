package Doubt;
/// Dispatch : calls child method behaviour using parent ref and signature.
/// if override child method otherwise parent could not see child new methdod
/// overcome this java provide typecasting with objects.  
/// aslo using interfaces.

interface Payment{
    default void pay(){
        System.out.println("Direct PayMent GatWay!.");
    };
}

class UPI implements Payment {
    @Override
    public void pay(){
        System.out.println("UPI-PayMent GateWay!.");
    }
}

class Card implements Payment {
    @Override
    public void pay() {
        System.out.println("Card-Payment GateWay!.");
    }

    public void directCash(){
        System.out.println("direct Card PayMent!.");
    }
}

public class AdvanceDispatch {
    public static void main(String[] args) {
        /// advance dispatch using type casting
        Payment payment = new UPI(); /// parent -> see child Down-Casting 

        if(payment instanceof Card){
            Card card =  (Card) payment;
            card.directCash();
        }
        /// [?] Downcasting  
    }
}
