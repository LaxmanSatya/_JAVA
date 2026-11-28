/*
4B) Stream API – Filter Attendance Below 75%
Concept: Stream API, filter() and collect().

Code:
*/

import java.util.*;
import java.util.stream.*;

class Main {
    public static void main(String[] args) {

        List<Integer> attendance =
                Arrays.asList(90, 65, 70, 85, 50);

        List<Integer> result = attendance.stream()
                .filter(a -> a < 75)
                .collect(Collectors.toList());

        System.out.println("Low Attendance: " + result);
    }
}


/*
Output:
Low Attendance: [65, 70, 50]


Explanation:
1. stream() creates a Stream from the list.
2. filter() selects attendance below 75.
3. collect() stores selected values in a new list.
4. The result contains only low-attendance students.
What is lazy evaluation?

Stream intermediate operations like filter() do not execute immediately.

They execute only when a terminal operation like collect() is called.

Example:
attendance.stream()
    .filter(a -> a < 75)
    .collect(Collectors.toList());


Here, collect() triggers the execution of the Stream pipeline.
*/