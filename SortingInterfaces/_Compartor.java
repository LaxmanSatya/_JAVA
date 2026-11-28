package SortingInterfaces;
import java.util.*;

import Employee;

/// '?':1 import jdk.internal.vm.annotation.*;;

class Employee extends Object{

    int id;
    String name;
    public Employee(int id, String name){
        if(id >= 0 && name != null)
        {
            this.id = id;
            this.name = name; 
        }
    }

    /* 
    '?':2

    @IntrinsicCandiate
    public native int lint();
    */

    @Override
    public String toString(){
        return "ID: "+id+", Name: "+name;
    }
}

public class _Compartor {
    public static void main(String[] args) {
        List<Employee> emps = new ArrayList<>();
        emps.add(new Employee(103, "CCCCC"));
        emps.add(new Employee(101, "BBBBB"));
        emps.add(new Employee(102, "AAAAA"));

        System.out.println("Before Sort and compare DS data Orgained by Insertion :\n"+emps);

        Comparator<Employee> idComparator = (e1, e2) -> Integer.compare(e1.id, e2.id);
        Collections.sort(emps, idComparator);
        System.out.println("Sorted by ID:\n"+ emps);
        System.out.println("Process finished.");

        // myown Comparator
        Comparator<Employee> nameComparator = (e1, e2) -> e2.name.compareTo(e1.name);
        Collections.sort(emps, nameComparator);
    }
}
