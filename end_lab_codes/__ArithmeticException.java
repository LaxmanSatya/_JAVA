public class __ArithmeticException {
    public static void main(String[] args) {

        try {
            int a = 10;
            int b = 0;

            System.out.println(a / b);
        }
        catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero");
        }
    }
}

/*
Output:-
========
Cannot divide by zero


Explanation
- try contains risky code.
- Dividing by zero causes ArithmeticException.
- catch handles the exception.
*/