/*
15. Modern Java Features – Sealed Class and var
15(a). Sealed Classes
Question: Demonstrate sealed classes and controlled inheritance.

Code
*/

sealed class Vehicle permits Car, Bike {
}

final class Car extends Vehicle {
}

final class Bike extends Vehicle {
}

class Main {
    public static void main(String[] args) {

        Car c = new Car();
        Bike b = new Bike();

        System.out.println("Car object created");
        System.out.println("Bike object created");
    }
}

/*
Output:-
=========

Car object created
Bike object created


Explanation
- sealed restricts inheritance.
- permits specifies which classes can extend Vehicle.
- final prevents further inheritance.
- Only permitted classes can directly extend Vehicle.
*/