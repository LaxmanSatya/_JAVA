/*
QUESTION 5
5A) Custom Exception – InvalidTransactionException
Concept: User-defined checked exception.

Code:
*/

import MyGPT.Bank;

class InvalidTransactionException extends Exception {

    InvalidTransactionException(String msg) {
        super(msg);
    }
}

class Bank {

    double balance = 5000;

    void withdraw(double amount)
            throws InvalidTransactionException {

        if (amount < 0 || amount > balance) {
            throw new InvalidTransactionException(
                "Invalid Transaction");
        }

        balance = balance - amount;

        System.out.println("Remaining Balance: " + balance);
    }
}

public class CustomExceptions{
    public static void main(String[] args) {

        Bank b = new Bank();

        try {
            b.withdraw(6000);
        }
        catch (InvalidTransactionException e) {
            System.out.println(e.getMessage());
        }
    }
}

/*
Output:
Invalid Transaction


Explanation:
1. InvalidTransactionException extends Exception.
2. It becomes a checked exception.
3. throw generates the exception.
4. throws declares the exception.
5. try-catch handles the exception.
How does it improve reliability, error tracking and debugging?
- Reliability: Prevents invalid transactions from being processed.
- Error tracking: Gives a meaningful message about the transaction failure.
- Debugging: Helps developers identify where and why an error occurred.
- Safety: Protects account balance from invalid withdrawal operations.
Remember:
- throw = Actually throws an exception.
- throws = Declares a possible exception.
*/