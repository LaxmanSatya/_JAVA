/*
11. Set Interface – HashSet and TreeSet
Question: Store email IDs, remove duplicates, check and remove elements, and sort them.

Code
*/

import java.util.*;

public class SetInterfaces {
    public static void main(String[] args) {

        HashSet<String> set = new HashSet<>();

        set.add("a@gmail.com");
        set.add("b@gmail.com");
        set.add("c@gmail.com");
        set.add("a@gmail.com");

        System.out.println("HashSet: " + set);

        System.out.println(
            set.contains("b@gmail.com"));

        set.remove("c@gmail.com");

        System.out.println("After remove: " + set);

        TreeSet<String> tree = new TreeSet<>(set);

        System.out.println("TreeSet: " + tree);
    }
}

/*
Output (HashSet order may vary):-
===================================

HashSet: [a@gmail.com, b@gmail.com, c@gmail.com]
true
After remove: [a@gmail.com, b@gmail.com]
TreeSet: [a@gmail.com, b@gmail.com]


Explanation
Method	Purpose
add()	Adds elements
contains()	Checks element
remove()	Removes element
HashSet	Removes duplicates
TreeSet	Sorts elements alphabetically
*/