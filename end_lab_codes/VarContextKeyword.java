/*
15(b). Type Inference using var
Question: Create a List using var and perform insertion, retrieval, iteration and deletion.

Code
*/
import java.util.*;

class VarContextKeyword{
    public static void main(String[] args) {

        var items = new ArrayList<String>();

        // Insertion
        items.add("Java");
        items.add("Python");
        items.add("React");

        // Retrieval
        System.out.println(items.get(0));

        // Iteration
        for (String s : items) {
            System.out.println(s);
        }

        // Deletion
        items.remove("Python");

        System.out.println("After deletion: " + items);
    }
}
/*
Output:-
=========

Java
Java
Python
React
After deletion: [Java, React]


Explanation
- var automatically identifies the variable type.
- add() inserts elements.
- get() retrieves an element.
- for-each iterates through elements.
- remove() deletes an element.  

Java 10+
*/