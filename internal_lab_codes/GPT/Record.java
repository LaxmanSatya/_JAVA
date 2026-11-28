/*
5B) Record in Java
Concept: Record, accessor methods and toString().

Code:
*/

record Student(int id, String name, int marks) {
}

class Main {

    void display(Student s) {

        System.out.println("Student Details:");
        System.out.println(s.toString());

        System.out.println("ID: " + s.id());
        System.out.println("Name: " + s.name());
        System.out.println("Marks: " + s.marks());
    }

    public static void main(String[] args) {

        Student s = new Student(101, "Charan", 90);

        Main m = new Main();

        m.display(s);
    }
}

/*
Output:
Student Details:
Student[id=101, name=Charan, marks=90]
ID: 101
Name: Charan
Marks: 90


Explanation:

a) How does Record work with a class?
- Record is used to store data.
- We create a Student record with id, name and marks.
- A normal class can create and access Student record objects.
- Records automatically provide constructor, accessor methods, equals(), hashCode() and toString().
b) Why is this keyword not required in Record?
- Record automatically creates fields for its components.
- It also generates a canonical constructor.
- We can access record values using accessor methods like s.name().
- Therefore, we don't need to manually write this.name = name.
c) How to use toString()?
System.out.println(s.toString());


It automatically displays all record component names and values.
Java 16+

Final Quick Revision – All Questions
Question	Topic	Important keyword
1A	While loop	while
1B	Stream API	map(), Function
2A	Constructor chaining	this()
2B	Generics	Comparable<T>
3A	Static block	static
3B	Book sorting	compareTo()
4A	Method overriding	@Override
4B	Stream API	filter(), collect()
5A	Custom exception	throw, throws
5B	Record	record

Important Java versions
Feature	Minimum Java version
Lambda expressions	Java 8
Stream API	Java 8
Generic methods	Java 5
Comparable	Java 1.2

Records	Java 16

My exam preparation advice: First practise the 10 programs by typing them yourself. Then revise the explanations and outputs. Pay special attention to this(), compareTo(), map(), filter(), collect(), throw and throws.

*/