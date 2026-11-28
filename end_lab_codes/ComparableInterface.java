/*
12. Comparable Interface – Product Sorting
Question: Sort products in ascending order based on price.

Code
*/

import java.util.*;

class Product implements Comparable<Product> {

    int productId;
    String productName;
    double price;

    Product(int id, String name, double price) {
        productId = id;
        productName = name;
        this.price = price;
    }

    public int compareTo(Product p) {
        return Double.compare(this.price, p.price);
    }

    public String toString() {
        return productName + " " + price;
    }
}

class ComparableInterface {
    public static void main(String[] args) {

        ArrayList<Product> list = new ArrayList<>();

        list.add(new Product(1, "Mobile", 20000));
        list.add(new Product(2, "Laptop", 50000));
        list.add(new Product(3, "Mouse", 500));

        System.out.println("Before sorting:");
        System.out.println(list);

        Collections.sort(list);

        System.out.println("After sorting:");
        System.out.println(list);
    }
}

/*
Output:-
================

Before sorting:
[Mobile 20000.0, Laptop 50000.0, Mouse 500.0]

After sorting:
[Mouse 500.0, Mobile 20000.0, Laptop 50000.0]


Explanation
1. Product implements Comparable.
2. compareTo() compares product prices.
3. Collections.sort() sorts the ArrayList.
4. Products are arranged from lowest price to highest price.
*/
