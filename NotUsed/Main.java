@FunctionalInterface
interface TriFunction<A, B, C, R> {
    
    // 1. Single Abstract Method (SAM)
    R apply(A a, B b, C c);

    // 2. Optional default method
    default void printInfo() {
        System.out.println("Executing a 3-argument functional interface");
    }

    // 3. Optional static utility method
    static boolean isNull(Object obj) {
        return obj == null;
    }
}

public class Main {
    public static void main(String[] args) {
        // Implementing via a Lambda Expression
        TriFunction<Integer, Integer, Integer, Integer> sumThree = (a, b, c) -> a + b + c;
        
        sumThree.printInfo();
        System.out.println("Sum: " + sumThree.apply(10, 20, 30)); // Output: 60

        // Implementing via a Method Reference
        TriFunction<String, String, String, String> concat = Main::joinWithDashes;
        System.out.println(concat.apply("2026", "11", "14")); // Output: 2026-11-14
    }

    private static String joinWithDashes(String s1, String s2, String s3) {
        return String.join("-", s1, s2, s3);
    }
}
