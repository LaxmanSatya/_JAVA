record Student(String name, String id){} /// in java 16 record is context keyword.

public class RecordClass {
public static void main(String[] args) {
    Student s = new Student("LaxmanSatyaCharan", "2500039100");
    System.out.println(s.name()+"-"+ s.id());
}    
}
