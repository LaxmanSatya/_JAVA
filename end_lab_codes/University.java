/*
5. Composition – University and Department
Question: Demonstrate strong association using Composition.

Code
*/

import java.util.*;

class Department {
    String name;

    Department(String name) {
        this.name = name;
    }
}

class University {

    ArrayList<Department> list = new ArrayList<>();

    University() {
        list.add(new Department("CSE"));
        list.add(new Department("ECE"));
    }

    void display() {
        for (Department d : list) {
            System.out.println(d.name);
        }
    }
}

class Main {
    public static void main(String[] args) {

        University u = new University();

        u.display();

        u = null;

        System.out.println("University reference removed");
    }
}

/*

Output:-
========

CSE
ECE
University reference removed


Explanation
1. University creates Department objects internally.
2. Departments are managed by University.
3. When University is no longer referenced, its Department objects become eligible for garbage collection if no other references exist.

Remember: Composition means strong ownership. Java garbage collection does not guarantee immediate destruction.
*/

