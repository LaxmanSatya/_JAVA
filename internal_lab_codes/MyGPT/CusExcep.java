package MyGPT;
class InvTransEx extends Throwable {
    public InvTransEx(){
        super("InvalidTransaction");
    }
    public InvTransEx(String mssg){
        super(mssg);
    }
    public InvTransEx(String mssg, Throwable cause){
        super(mssg, cause);
    }
}

class Bank{
    double balance = 5000;

    void withdraw(double amount) throws InvTransEx{
        if(amount < 0 || amount > balance){
            throw new InvTransEx("HelloException");
        }

        balance = balance - amount;
        System.out.println("Balance: "+balance);
    }
}

public class CusExcep {
    static String blue = "\033[94m", black = "\033[0m"; /// static provide stable and standard memory slot to access jvm with there class name .
    public static void main(String[] args) {
        Bank b = new Bank();

        try {
            b.withdraw(6000);
        } catch (InvTransEx ite) {
            System.err.println(ite.getMessage());
        }
        finally{
            System.out.println(CusExcep.blue+"Process.(finished)"+CusExcep.black);
        }
    }    
}
