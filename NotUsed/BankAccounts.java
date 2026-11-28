import java.util.*;

class BankAccount implements Comparable<BankAccount>
{
    long  AccountNumber;
    long balance;

    String CustomID;
    String AccountHolder;

    // paramterized one
    public BankAccount(
        long AccountNumber,
        long balance,
        String CustomID,
        String AccountHolder
        
    ){
        if(AccountNumber > 0 && CustomID != null && balance > 0 && AccountHolder != null){
            this.AccountNumber = AccountNumber;
            this.balance = balance;

            this.CustomID = CustomID;
            this.AccountHolder = AccountHolder;
        }
    }

    /// class itself comparsion /// Class reference here memory object create where : mian
    @Override 
    public int compareTo(BankAccount Account){
        return Long.compare(this.balance, Account.balance); /// return 0 x==y; return -ve x < y; return +ve x > y
    }

    /* Change Behaviour of default Object.toString() for class return output*/
    @Override 
    public String toString(){
        return "\nAccountHolder: "+AccountHolder+", \nAccount Balance: "+ balance +", \nAccountNumber: "+AccountNumber+", \nCustomerID: "+CustomID+"\n";
    }
}

public class BankAccounts{
    public static void main(String[] args) {
        
        System.out.println("\033[93m Software Initalizing...\033[0m");
        try {

            /* [ComplexStop]
            Map<String,String>  account_holder = new HashMap<>();
            Map<String, String> custom_id = new HashMap<>();

            Map<String, Long>   account_number = new HashMap<>();
            Map<String, Long>   balance = new HashMap<>();

            account_holder.put("", "");
            account_holder.put("", "");
            account_holder.put("", "");
            account_holder.put("", "");

            custom_id.put("", "");
            custom_id.put("", "");
            custom_id.put("", "");
            custom_id.put("", "");

            account_number.add("", 0);
            account_number.put("", 0);
            account_number.put("", 0);
            account_number.put("", 0);
             
            account_holder.put("", "");
            account_holder.put("", "");
            account_holder.put("", "");
            account_holder.put("", "");
            */

            List<BankAccount> account = new ArrayList<>();
            
            account.add(new BankAccount(18009282, 32000, "251CR1","R.Charan"));
            account.add(new BankAccount(18009090,31000 , "252CR1", "r.Laxman"));
            account.add(new BankAccount(18009692, 52000, "253CR1","r.satya"));

            System.out.println("before comapre itself : "+account);

            Collections.sort(account);

            /* Help with iterators method sort to emps class list iterator.Collections.sort(emps) */
            System.out.println("After Compare itself : "+account); 

            
        } catch (Exception e) {
            System.out.println("\033[91mError\033[0m: "+e.getClass().getSimpleName()+" : \033[94m"+e.getMessage()+" \033[0m");
        }
        finally{
            System.out.println("\033[96mProcess Finished.\033[0m");
        }
    }
}
