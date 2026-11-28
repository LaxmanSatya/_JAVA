/*
1B) Stream API – map(), Lambda and Function Interface
Concept: Convert student marks into grades.

Code:
*/
import java.util.*;
import java.util.function.*;

class StreamAPI {
    public static void main(String[] args) {

        List<Integer> marks = Arrays.asList(95, 75, 55, 90);

        Function<Integer, String> grade = m -> {
            if (m >= 80)
                return "A";
            else if (m >= 60)
                return "B";
            else
                return "C";
        };

        List<String> result = marks.stream()
                .map(grade)
                .toList();

        System.out.println(result);
    }
}

/*
Output:
[A, B, C, A]


Explanation:
- map() converts each mark into a grade.
- Lambda expression provides the conversion logic.
- Function<Integer, String> takes Integer as input and returns String as output.
- map() applies the Function to every element in the Stream.
Why Function interface?

Function<T,R> represents one input and one output.
- T = Input type (Integer).
- R = Return type (String).
*/