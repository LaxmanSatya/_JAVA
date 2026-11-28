/*
1. Parameterized Constructor – Employee
Question: Create an Employee class with empid and empname. Print the employee name if the employee ID is even.
*/

public class Employee {
    int empid;
    String empname;

    Employee(int id, String name) {
        empid = id;
        empname = name;
    }

    public static void main(String[] args) {
        Employee e1 = new Employee(102, "Charan");
        Employee e2 = new Employee(103, "Ravi");

        if (e1.empid % 2 == 0) {
            System.out.println(e1.empname);
        }

        if (e2.empid % 2 == 0) {
            System.out.println(e2.empname);
        }
    }
}

/*
OUTPUT:- Charan
======

Explanation
1. Constructor initializes employee ID and name.
2. % 2 == 0 checks whether ID is even.
3. If even, print employee name.
*/