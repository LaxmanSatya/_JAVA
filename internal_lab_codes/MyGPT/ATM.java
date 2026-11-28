package MyGPT;

public class ATM {
    public static void main(String[] args) {
        var balance = 0;
        var withdraw = 1500;

        System.out.println("Inital Amount: "+balance);
        while(balance>0){
            System.out.println("Withdraw: "+withdraw);
            balance = balance - withdraw;
            System.out.println("Balance: "+balance);
        }
        System.out.println("Process.(Finished)");
    }
}
