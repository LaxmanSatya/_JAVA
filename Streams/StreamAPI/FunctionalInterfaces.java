import java.util.function.Predicate;

public class FunctionalInterfaces{
    public static void main(String []args){ /// IO.println(object)
        Predicate<Integer> tof = (value) -> value%2==0;
        System.out.println(tof.test(10));

        String obj = tof.toString();
        IO.println(obj);
    }
}
