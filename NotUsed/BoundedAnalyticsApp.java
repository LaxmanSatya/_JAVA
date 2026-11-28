import java.util.List;
public class BoundedAnalyticsApp {
    // Bounded Generic Method: Restricts T to subclasses of Number
    public static <T extends Number> double calculateAverage(List<T> values) {
        if (values == null || values.isEmpty()) return 0.0;
        double sum = 0.0;
        for (T val : values) {
            sum += val.doubleValue(); // safely call Number methods
        }
        return sum / values.size();
    }

    public static void main(String[] args) {
        List<Double> transactionAmounts = List.of(45.50, 120.00, 15.99);
        List<Integer> dailySteps = List.of(5400, 8200, 10300);
        System.out.println("Average Transaction Amount: INR" + calculateAverage(transactionAmounts));
        System.out.println("Average Daily Steps: " + calculateAverage(dailySteps));
    }
}
