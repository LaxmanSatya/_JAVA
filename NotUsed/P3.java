/*
Task 3: Using Function<T, R> for Data Transformation
    • Scenario: A text-processing application needs to normalize user-submitted product tags by converting string inputs into uppercase and appending a system hash symbol (#).

    • Problem Statement:

        1. Use Function<String, String> to implement a transformation rule that takes a lowercase product tag (e.g., "electronics"). 
        2. Transform it to uppercase and concatenate "#" at the end (e.g., "java#").
        3. Apply this function to input tags: "java", "programming", and "cloud".



*/

/*
import java.util.function.Function;

public class Task3_TagTransformer {
    public static void main(String[] args) {
        // Function to transform string: uppercase and append '#'
        Function<String, String> normalizeTag = tag -> tag.toUpperCase() + "#";

        String[] tags = {"java", "programming", "cloud"};

        for (String t : tags) {
            System.out.println("Original: " + t + " | Transformed: " + normalizeTag.apply(t));
        }
    }
}
*/

import java.util.function.Function;

public class P3 {
    public static void main(String[] args) {
        // Function to transform string: uppercase and append '#'
        Function<String, String> normalizeTag = tag -> tag.toUpperCase() + "#";

        String[] tags = {"java", "programming", "cloud"};

        for (String t : tags) {
            System.out.println("Original: " + t + " | Transformed: " + normalizeTag.apply(t));
        }
    }
}
