/*
7. Abstraction – Employee and Manager
Question: Create an abstract Employee class and implement calculateSalary() in Manager.

Code
*/
abstract class Employee {

    int empId;
    String empName;

    Employee(int id, String name) {
        empId = id;
        empName = name;
    }

    void displayDetails() {
        System.out.println(empId);
        System.out.println(empName);
    }

    abstract void calculateSalary();
}

class Manager extends Employee {

    Manager(int id, String name) {
        super(id, name);
    }

    void calculateSalary() {
        System.out.println("Salary: 50000");
    }
}

class Abstraction {
    public static void main(String[] args) {

        Manager m = new Manager(101, "Charan");

        m.displayDetails();
        m.calculateSalary();
    }
}

/*
101
Charan
Salary: 50000


Explanation
1. abstract creates an abstract class.
2. Abstract methods have no body.
3. Manager extends Employee.
4. Manager implements calculateSalary().
5. Manager object accesses inherited methods.
*/