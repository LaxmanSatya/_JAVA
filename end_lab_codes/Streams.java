/*
13. Stream API – Increase Employee Salary by 5000
Question: Increase salary by 5000 if current salary is more than 40,000 using Stream API.

Code
*/
import java.util.*;

class Employee {
    String name;
    double salary;

    Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }
}

class Main {
    public static void main(String[] args) {

        List<Employee> list = Arrays.asList(
            new Employee("Charan", 50000),
            new Employee("Ravi", 30000),
            new Employee("Kiran", 45000)
        );

        list.stream()
            .filter(e -> e.salary > 40000)
            .forEach(e -> {
                e.salary += 5000;
                System.out.println(e.name + " " + e.salary);
            });
    }
}
/*
Output:-
=========

Charan 55000.0
Kiran 50000.0


Explanation
- stream() processes collection elements.
- filter() selects employees with salary above 40000.
- forEach() performs an operation on each selected employee.
- += 5000 increases salary.
*/