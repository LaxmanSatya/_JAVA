/*
3B) Comparable – Sort Books Alphabetically
Concept: Comparable interface and compareTo().

Code:
*/

import java.util.*;

class Book implements Comparable<Book> {

    String title;

    Book(String title) {
        this.title = title;
    }

    public int compareTo(Book b) {
        return this.title.compareTo(b.title);
    }

    public String toString() {
        return title;
    }
}

class ComparableInterfaces {
    public static void main(String[] args) {

        ArrayList<Book> list = new ArrayList<>();

        list.add(new Book("Python"));
        list.add(new Book("Java"));
        list.add(new Book("C Programming"));

        Collections.sort(list);

        System.out.println(list);
    }
}

/*
Output:
[C Programming, Java, Python]


Explanation:
1. Book implements Comparable.
2. compareTo() compares book titles alphabetically.
3. Collections.sort() sorts the books.
4. The natural ordering is alphabetical order of titles.
Remember: Comparable is used to define natural sorting order.
*/
