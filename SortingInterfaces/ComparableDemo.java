import java.util.*;

import Comparator.Employee;

class Employee implements Comparable<Employee>{
    int id;
    String name;
    int salary;

    public Employee(
        int id,
        String name,
        int salary
    ){
        if(!(id < 0) && name != null && salary > 0){
            this.id = id;
            this.name = name;
            this.salary = salary;
        }
    }

    @Override 
    public int compareTo(Employee other){
        return Integer.compare(this.salary, other.salary);
    }

    @Override 
    public String toString(){
        return "ID: "+id+", Name: "+name+", Salary: "+salary;
    }
}


public class ComparableDemo {
    public static void main(String[] args) {
        try{
            List<Employee> emps = new ArrayList<>();
            emps.add(new Employee(39100, "Laxman", 2000000));
            emps.add(new Employee(391000, "Satya", 2000000));
            emps.add(new Employee(3910000, "Charan", 1000000));

            System.out.println("before comapre itself : "+emps);

            Collections.sort(emps);

            /* Help with iterators method sort to emps class list iterator.Collections.sort(emps) */
            System.out.println("After Compare itself : "+emps); 
        } catch(Exception e){
            System.err.println(e.getClass().getSimpleName() + " : "+e.getMessage());
        }
        finally{
            System.out.println("\033[96mProcess Completed.\033[0m");
        }
          }
}
