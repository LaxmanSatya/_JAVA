import java.util.*;

public class _BoundedAnalyticsApp {
    /// Accept Specific Generic Types Only; Restrict Unneccessary Generic types
    public static <T extends Number> double calculateAverage(List<T> values) {
        /// after acceptable type perform operations
        if(values == null || values.isEmpty()){
            return 0.0;
        }
        double sum = 0.0;
        for (T val : values) {
            sum += val.doubleValue();
        }
        return sum/values.size();
    }
    public static void main(String[] args){
        List<Double> transactionAmounts = List.of(45.50, 120.0, 15.99);
        List<Integer> dailySteps = List.of(5400, 8200, 10300);

        System.out.println("Average Transaction Amount: "+calculateAverage(transactionAmounts)+"INR"); // Double inputs
        System.out.println("Average Daily Steps: "+calculateAverage(dailySteps)); // Float inputs
    }
}
