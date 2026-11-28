import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

class Student
{
    private String studentId;
    private int examMarks; // outof 50
    private int internalMarks; /// outof 25

    public Student(String studentId, int examMarks, int internalMarks){
        // via constructor to assign. to class Attributes.
        this.studentId = studentId;
        this.examMarks = examMarks;
        this.internalMarks = internalMarks;
    }

    /* Getters to access private columns and easy to get and more effective */
    public int getExamMarks(){
        return examMarks;
    }

    public int getInternalMarks(){
        return internalMarks;
    }

}


public class FMCExample{
    public static void main(String[] args) {
        List<Student> students = Arrays.asList(
            new Student("S101", 30, 15),
            
            new Student("S102", 42, 22),
            new Student("S103", 48, 24),
            new Student("S104", 35, 18),
            new Student("S105", 50, 25)
        );

        // create stream pipeline
        List<Double> finalScoreList = students.stream()
        .map(student->{
            double totalOutOf75 = student.getExamMarks()+student.getInternalMarks();
            return (totalOutOf75/75.0)*100.0; /// 75 is total marks
        })
        .filter(percentage -> percentage > 75.0)
        /// we can comment in between
        .map(score -> score+5.0)
        .collect(Collectors.toList());

        /// display final compiled student report
        System.out.println("Final List of Rewarded Student Scores (> 75%): " + finalScoreList);
    }
}
