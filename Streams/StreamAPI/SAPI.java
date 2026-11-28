/// STAGNANT BEHAVIOUR MEANS DATA STABLED NOT GROWING DEVELOPING
/*
The Java Stream API provides a functional approach to processing collections of data. It breaks data operations into a pipeline consisting of a source, zero or more intermediate operations (which transform the stream), and a terminal operation (which completes the stream and produces a result).
Here is a complete, copy-pasteable example demonstrating the most common Stream operations like filter, map, sorted, and collect
*/

/*
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StreamApiDemo {
    public static void main(String[] args) {
        // 1. Data Source
        List<String> names = Arrays.asList("Alice", "Bob", "Charlie", "David", "Andrew");

        // 2. Stream Pipeline
        List<String> result = names.stream()
            .filter(name -> name.startsWith("A"))       // Intermediate: Filter elements
            .map(String::toUpperCase)                   // Intermediate: Transform elements
            .sorted()                                   // Intermediate: Sort elements
            .collect(Collectors.toList());              // Terminal: Gather results into a new List

        // 3. Print Output
        System.out.println("Filtered & Transformed Names: " + result);
        
        // Quick Terminal Operation Example: forEach
        System.out.println("--- Printing remaining elements with forEach ---");
        result.forEach(System.out.println);
    }
}

*/

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class SAPI{
public static void main(String[] args) {
    List<String> names = Arrays.asList("A","B","C","D","E","F","G","H","J","K","L","M","N","O","P","Q","R","S","T","U","V","W","X","Y","Z");

    List<String> result = names.stream()
    .filter(name->name.startsWith("A")).map(String::toLowerCase).collect(Collectors.toList());

    System.out.println("Filtered & Transformed Names: "+result);

    System.out.println("--- Printing remaining elements with forEach ---");
    result.forEach(System.out::println);
}
}