/*
10. Multiple Exception Handling using Try-with-Resources
Question: Handle IOException, ArithmeticException and NumberFormatException using try-with-resources.

Code
*/
import java.io.*;

class TryWithResources {
    public static void main(String[] args) {

        try (BufferedReader br =
             new BufferedReader(new StringReader("10"))) {

            int n = Integer.parseInt(br.readLine());

            System.out.println(100 / (n - 10));
        }
        catch (IOException e) {
            System.out.println("IO Exception");
        }
        catch (ArithmeticException e) {
            System.out.println("Arithmetic Exception");
        }
        catch (NumberFormatException e) {
            System.out.println("Number Format Exception");
        }
    }
}

/*
Output:-
=========
Arithmetic Exception


Explanation
- try-with-resources automatically closes resources.
- BufferedReader reads data.
- Integer.parseInt() converts String into integer.
- Division by zero causes ArithmeticException.
- Different catch blocks handle different exceptions.
To test NumberFormatException, change "10" to "abc".
*/