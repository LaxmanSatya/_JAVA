import java.util.*;

public class BoundTypesExpo {
    public static <T extends Number> double calculateAverage(List<T> values) {
        if(values == null || values.isEmpty()) {
            return 0.0;
        }
    } 
    public static void main(String[] args) {
        
    }
}