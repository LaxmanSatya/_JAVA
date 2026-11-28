// import 
import java.util.Arrays;
import java.util.List;


public class WithStreams{
    public static void main(String []args){
        List<Integer> numbers = Arrays.asList(10,203,203,2108);

        int value = numbers.stream()
        .filter(n -> n%2==1 && n < 2000)
        .map(n->n*n)
        .reduce(0, (a, b)->a+b);

        System.out.println(value);

         List<String> names = Arrays.asList("java", "python", "react");

         names.stream()
         .map(name -> name.toUpperCase())
        .forEach(System.out::println);
    }
}