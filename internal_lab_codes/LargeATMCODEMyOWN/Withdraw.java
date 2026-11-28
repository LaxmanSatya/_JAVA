import java.util.Scanner;

class Bank{
    private double balance = 100000;

    /// balance getter.
    public double getBalance(){
        return balance;
    }
    private void _withdraw(double  withdrawAmount){
        balance = balance - withdrawAmount;
    }
    public void withdraw(double withdrawAmount){
        if(withdrawAmount > 0 && balance != 0){
            System.err.println("Opening...");
            System.err.println("------------------------------------BANK---------------------------------------");
            System.out.println("Withdraw initaliting...");
            _withdraw(withdrawAmount);
            System.out.println("Withdraw Success:) Balance: "+getBalance());
            System.err.println("------------------------------------WithDraw-----------------------------------");
        }
        if(withdrawAmount<=0){
            System.err.println("!Invaild amount Entered.");
        }
    }
}

public class Withdraw implements AutoCloseable{
    @Override
    public void close() {
        System.out.println("Resources Closed. Successfully");
    }
    public static void main(String []args){
        try(Scanner sc = new Scanner(System.in)) /// try with resources automaically closed
        {
            Bank bob =  new Bank();
            while(true){
                if(bob.getBalance() == 0){
                    break;
                } else {
                    System.out.print("Enter Amount : ");
                    double amount = sc.nextDouble();
                    System.out.println();
                    if()
                    {
                        bob.withdraw(amount);
                    }
                }
            } 
        } catch (Exception e) {
            System.err.println("Error: "+e.getMessage());
        }
        finally{
            System.err.println("\nProcess Finished.\n");
        }
    }
}

/*
Inference : Code Successfully Executed 
*/