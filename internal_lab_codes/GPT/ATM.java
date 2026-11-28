/*
QUESTION 1
1A) ATM Withdrawal using While Loop
Concept: While loop

Code:
*/
public class ATM {
    public static void main(String[] args) {

        int balance = 3000;
        int withdrawal = 1000;

        System.out.println("Inital Balanace: "+balance);
        while (balance>0) {
            
            System.out.println("Withdraw: " + withdrawal);

            balance = balance - withdrawal;

            System.out.println("Balance: " + balance);
        }
    }
}
/*
Output:
Withdraw: 1000
Balance: 2000
Withdraw: 1000
Balance: 1000
Withdraw: 1000
Balance: 0
Balance is zero


Explanation:
1. Initially balance is 3000.
2. The while loop checks whether balance is greater than zero.
3. Every time, 1000 is withdrawn.
4. The loop stops when balance becomes zero.
*/