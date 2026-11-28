package Comparsion;
//// [status] : not completed :. 1st line error 
import java.util.*;
/// internally logc work so Comparable
class Employee implements Comparable<Employee>{
    int id;
    String name;
    int salary;

    public Employee(int id, String name, int salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    @Override /// compare employee ids 
    public int compareTo(Employee other){
        return Integer.compare(this.id, other.id); /// integer class static method .compare(int, int) and return compare result.
    }

    /// customize/ change behavior of toString()
    @Override
    public String toString(){
        return "ID: " + id + ", Name: " + name + ", Salary: INR " + salary+"\n";
    }

}

public class ComparsionDemo {
    public static void main(String[] args) {
        List<Employee> emps = new ArrayList<>(); /// Employee type add
        emps.add(new Employee(10, "R", 50000));
        emps.add(new Employee(4,"Laxman", 100000));
        emps.add(new Employee(5, "Satya", 180000));
        emps.add(new  Employee(6, "Charan",200000));
        System.out.println("Collection List: "+emps);

        Collections.sort(emps); /// Collections FrameWork; /// Collections.sort() only ascending returns

        System.out.println("After Sort"+emps);
    }
}
