/*
Task 1: Custom Functional Interface with Parameters 
    • Scenario: An e-commerce platform needs a flexible discounting engine. You need to create a custom functional interface to compute the final price after applying a percentage discount to an item's base price.

    • Problem Statement:

        1. Define a functional interface named DiscountCalculator with a single abstract method double applyDiscount(double price, double discountPercentage);.

        2. In your main method, implement this interface using a lambda expression.

        3. Calculate and print the final price for an item with a base price of 2500.0 and a 15% discount.
*/

/*
TEST CODE:-
===========
@FunctionalInterface /// annotation
interface DiscountCalculator {
    double applyDiscount(double price, double discountPercentage);
}

public class Task1_DiscountApp {
    public static void main(String[] args) {
        // Lambda implementation matching the interface signature
        DiscountCalculator finalPrice = (price, percentage) -> price - (price * (percentage / 100.0));

        double basePrice = 2205.0;
        double discount = 15.0;
        
        System.out.println("Base Price: " + basePrice);
        System.out.println("Discount: " + discount + "%");
        System.out.println("Final Price after discount: " + finalPrice.applyDiscount(basePrice, discount));
    }
}
*/

@FunctionalInterface 
interface DiscountCalculator{
    double applyDiscount(double price, double discountPercentage);
}

public class P1
{
    public static void main(String[] args) {
        // lambda 
        DiscountCalculator finalPrice = (price, percentage)-> price-(price*(percentage/100)); // one line syntax only

        double basePrice = 2205.0;
        double discount = 15.0;

        System.out.println("Base Price: "+basePrice);
        System.out.println("Discount: "
            +discount+"%"
        );
        System.out.println("Final Price after discount: "+finalPrice.applyDiscount(basePrice, discount));
    }
}
