/*
9. Weak Association – Aggregation
Question: Create Professor independently and pass the Professor object into Department.

Code
*/

class Professor {

    String name;

    Professor(String name) {
        this.name = name;
    }
}

class Department {

    Professor p;

    Department(Professor p) {
        this.p = p;
    }

    void display() {
        System.out.println(p.name);
    }
}

public class Assocation {
    public static void main(String[] args) {

        Professor p = new Professor("Ramesh"); /// aggreation

        Department d = new Department(p); /// composition

        d.display();

        d = null; /// if nullify department also nullify

        System.out.println("Department removed");

        System.out.println("Professor still exists: " + p.name);
    }
}

/*
Output
=======

Ramesh
Department removed
Professor still exists: Ramesh


Explanation
1. Professor object is created independently.
2. Department receives the Professor object.
3. Department does not own the Professor.
4. Even after removing Department, Professor still exists because p references it.
Remember:
- Composition = Strong association.
- Aggregation = Weak association.
*/