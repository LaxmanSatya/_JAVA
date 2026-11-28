/*
2B) Generic Method – compareMax()
Concept: Generics and Comparable interface.

Code:
*/

class GenComparable {

    static <T extends Comparable<T>> T compareMax(T a, T b) {

        if (a.compareTo(b) > 0)
            return a;
        else
            return b;
    }

    public static void main(String[] args) {

        int a = 50000;
        int b = 60000;

        System.out.println("Maximum Salary: " +
                compareMax(a, b));
    }
}

/*
Output:
Maximum Salary: 60000


Explanation:
- T represents a generic data type.
- extends Comparable<T> restricts T to types that support comparison.
- compareTo() compares two values.
- If a is greater, return a; otherwise return b.
Why bounded types are necessary?

Without the bound, Java cannot guarantee that objects support compareTo(). The bound ensures that comparison is available and checked at compile time.
*/
