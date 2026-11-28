/*
6. Hierarchical Inheritance – Bank Account
Question: Create BankAccount parent class and SavingsAccount and CurrentAccount child classes.

Code
*/
class BankAccount {

    int accountNumber;
    String holderName;
    double balance;

    BankAccount(int n, String name, double b) {
        accountNumber = n;
        holderName = name;
        balance = b;
    }

    void displayAccountDetails() {
        System.out.println(accountNumber);
        System.out.println(holderName);
        System.out.println(balance);
    }
}

class SavingsAccount extends BankAccount {

    double interestRate;

    SavingsAccount(int n, String name, double b, double r) {
        super(n, name, b);
        interestRate = r;
    }

    void calculateInterest() {
        System.out.println("Interest: " +
                (balance * interestRate / 100));
    }
}

class CurrentAccount extends BankAccount {

    double overdraftLimit;

    CurrentAccount(int n, String name, double b, double limit) {
        super(n, name, b);
        overdraftLimit = limit;
    }

    void checkOverdraft(double amount) {
        if (amount <= balance + overdraftLimit) {
            System.out.println("Withdrawal allowed");
        } else {
            System.out.println("Withdrawal denied");
        }
    }
}

public class Inheritance {
    public static void main(String[] args) {

        SavingsAccount s =
                new SavingsAccount(101, "Charan", 10000, 5);

        CurrentAccount c =
                new CurrentAccount(102, "Ravi", 5000, 2000);

        s.displayAccountDetails();
        s.calculateInterest();

        c.checkOverdraft(6000);
    }
}

/*
OUTPUT:-
==========

101
Charan
10000.0
Interest: 500.0
Withdrawal allowed


Explanation
- BankAccount is the parent class.
- SavingsAccount and CurrentAccount are child classes.
- extends is used for inheritance.
- super() calls the parent constructor.
- Both child classes inherit common properties.
*/