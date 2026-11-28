/*

Scenario 3: Constructor Overloading (Compiler Error)

If your class has two constructors that take different object types, passing null directly causes a compiler error because Java doesn't know which constructor to pick:
java
public class User {
    public User(String name) { ... }
    public User(Integer id) { ... }
}

// Usage:
User u = new User(null); // COMPILER ERROR: reference to User is ambiguous
*/

import java.util.ArrayList;
import java.util.List; // interface
import java.util.Optional; // ArrayList class implements List interface by List<T> ref = new ArrayList<>();

class Student{
    String studentid;
    String dob;
    String mailid;
    public Student(String studentid, String dob, String mailId){
        this.studentid = studentid;
        this.dob = dob;
        this.mailid = mailId;
    }
    
}

public class OptionalNullSafe{
    public static void main(String[] args) {
            Student ref1 = new Student("2500039100", "08-01-2006","sc8209846@gmail.com");
            Student ref2 = new Student("2500039101", "09-01-2006","qlaxmansatyacharan369@gmail.com");
            List<Student> list = new ArrayList<>();
            list.add(ref1);
            list.add(ref2);
            
            /// Optinal is fetch-approch not stream approch 
            String useable = Optional.ofNullable(ref1.mailid).map(id->id.trim().toUpperCase()).orElse("Student Mail Id Not existed.");
            System.out.println(useable);

    }
}