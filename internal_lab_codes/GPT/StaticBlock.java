/*
QUESTION 3
3A) Static Block and Constructor Execution Order
Concept: Static variable, static block and constructor.

Code:
*/

/// class name iniatalilly Bank
class StaticBlock {

    static double interestRate;

    static {
        interestRate = 7.5;
        System.out.println("Static block executed");
    }

    StaticBlock() {
        System.out.println("Account Created");
    }

    public static void main(String[] args) {

        StaticBlock b1 = new StaticBlock();
        StaticBlock b2 = new StaticBlock();
        StaticBlock b3 = new StaticBlock();

        System.out.println("Interest Rate: " + interestRate);
    }
}

/*
Output:
Static block executed
Account Created
Account Created
Account Created
Interest Rate: 7.5


Explanation:

Execution order:
1. Static variable is initialized.
2. Static block executes only once when the class is initialized.
3. First object is created and constructor executes.
4. Second object is created and constructor executes.
5. Third object is created and constructor executes.
6. Finally, interest rate is printed.
Remember:
- Static block executes only once.
- Constructor executes every time an object is created.
*/