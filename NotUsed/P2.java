/*

Task 2: Using Predicate<T> for Data Filtering
    • Scenario: A university admissions office wants to filter candidate applicant scores to check eligibility for an advanced tech scholarship.

    • Problem Statement:

        1. Use Predicate<Integer> to create a rule isEligible that checks if an entrance exam score is greater than or equal to 75. 
        2. Test the predicate with three different student scores: 68, 82, and 75, and print out whether they qualify or not.


*/

/*
import java.util.function.Predicate;

public class Task2_ScholarshipFilter {
    public static void main(String[] args) {
        // Predicate checking if score is >= 75
        Predicate<Integer> isEligible = score -> score >= 75;

        int[] scores = {68, 82, 75};

        for (int score : scores) {
            System.out.println("Score " + score + " qualifies for scholarship? " + isEligible.test(score));
        }
    }
}
*/
import java.util.function.Predicate;
public class P2{
    public static void main(String[] args) {
        // Predicate checking if score is >= 75
        Predicate<Integer> isEligible = score -> score >= 75;

        int[] scores = {68, 82, 75, 92};

        for (int score : scores) {
            System.out.println("Score " + score + " qualifies for scholarship? " + isEligible.test(score));
        }
    }
}