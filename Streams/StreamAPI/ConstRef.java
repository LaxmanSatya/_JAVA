/// [MKL] ::: Make Later Of Functional Interfaces Done.
import java.util.function.Function;
import java.util.function.Supplier;

class Student{
    String name;
    Student() { this.name = "default"; }
    Student(String name) { this.name = name; }

}

public class ConstRef{
    public static void main(String []args){
        /// no parameterized constructor call by Supplier /// default constructor for supplyer
        @SuppressWarnings("unused")
        Supplier<Student> lambda1 = () -> new Student();
        Supplier<Student> ref1 = Student::new; /// cleanShort end xz
        Student s1 = ref1.get();

        IO.println(s1.toString());

        /// Functional for argumented Constructor
        @SuppressWarnings("unused")
        Function<String,Student> lambda2 = (name) -> new Student(name);
        Function<String,Student> ref2    = Student::new;
        Student s2 = ref2.apply("Alexnet");

        IO.println(s2.toString());

        /// [TODO] ::: MyBug :: Not Display ouput because it dont know of how understand this concept
    }
}