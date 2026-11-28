package Comparator;
import java.util.*;

class Employee {
    int id;
    String name;
    int salary;

    public Employee(int id, String name, int salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Salary: INR " + salary+"\n";
    }
}

public class ComparatorDemo {
    public static void main(String[] args) {
        List<Employee> emps = new ArrayList<>();
        emps.add(new Employee(103, "CCCCC", 50000));
        emps.add(new Employee(101, "BBBBB", 70000));
        emps.add(new Employee(102, "AAAAA", 60000));

        System.out.println("Insertion order :\n" + emps);

        // 1. Sort by ID using Collections.sort() with a lambda comparator
        Comparator<Employee> idComparator = (e1, e2) -> Integer.compare(e1.id, e2.id); /// function

        Collections.sort(emps, idComparator);
        System.out.println("Sorted by ID:\n" + emps);

        // 2. Sort by Name using Collections.sort() with a lambda comparator
        Comparator<Employee> nameComparator = (e1, e2) -> e1.name.compareTo(e2.name);
        Collections.sort(emps, nameComparator);
        System.out.println("\nSorted by Name:\n" + emps);

        // 3. Sort by Salary using Collections.sort() with a lambda comparator
        Comparator<Employee> salaryComparator = (e1, e2) -> Integer.compare(e1.salary, e2.salary);
        Collections.sort(emps, salaryComparator);
        System.out.println("\nSorted by Salary:\n" + emps);
    }
}