
/// wrapping data variables methods and restict direct access to the data.
class DigitWallet{
    private double _balance;
    private String _walletId;

    DigitWallet(double initalDeposit, String walletId){
        this._balance = initalDeposit > 0 ? initalDeposit : 0;
        this._walletId = walletId != null ? walletId : "WalletId Missing";
    }

    /// control access read only
    ///
    public double getBalance(){
        return _balance;
    } 
    public String getWalletId(){
        return _walletId;
    }

    public void deposit(double amount){
        if(amount == 0){
            System.out.println("Deposit amount must be gretaer than zero.");
            return;
        }
        if(amount <0){
            System.out.println("Deposit must be non negative");
            return;
    
        }
        if(amount > 0){
            this._balance += amount;
            System.out.println("Success");
        }
    }
    public void withdraw(double amount){
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be positive!");
            return;
        }
        if (amount > this._balance) {
            System.out.println("Declined: Insufficient funds!");
            return;
        }
        // Deduct money safely
        this._balance -= amount;
        System.out.println("Successfully withdraw"+amount);
    }
}

public class Encap {
    public static void main(String[] args) {
        DigitWallet myWallet = new DigitWallet(1000000,"W12345");

    myWallet.withdraw(150);     // ❌ Output: "Declined: Insufficient funds!" (Rule enforced!)
    myWallet.deposit(50);       //  Output: "Successfully deposited $50."
    myWallet.withdraw(30);      //  Output: "Successfully withdrew $30."
    System.out.println(myWallet.getBalance()); // 💸 Output: 120 (Safely updated)
    }
}
