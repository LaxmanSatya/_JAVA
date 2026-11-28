/*
QUESTION 4
4A) Method Overriding – Employee and Manager
Concept: Method overriding and runtime polymorphism.

Code:
*/
class Employee {

    void calculateSalary() {
        System.out.println("Employee Salary: 30000");
    }
}

class Manager extends Employee {

    @Override
    void calculateSalary() {
        System.out.println("Manager Salary: 50000");
    }
}

public class Overriding {
    public static void main(String[] args) {

        Manager m = new Manager();

        m.calculateSalary();
    }
}

/*
Output:
Manager Salary: 50000


Explanation:
1. Employee has calculateSalary().
2. Manager extends Employee.
3. Manager overrides the parent method.
4. When Manager object calls the method, Manager's implementation executes.
Why overriding?

Overriding allows a child class to provide its own implementation of a parent class method.

Important clarification: Method overriding uses runtime method dispatch, not compile-time resolution. The actual object type determines which overridden method executes. Compile-time resolution is used for method overloading.
*/