import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

// Standalone data model class for this file

class SaleRecord {

    private String branchName;

    private int quantitySold;

    private double unitPrice;

    public SaleRecord(String branchName, int quantitySold, double unitPrice) {

        this.branchName = branchName;

        this.quantitySold = quantitySold;

        this.unitPrice = unitPrice;

    }

    public int getQuantitySold() { 

        return quantitySold; 

    }

    public double getTotalItemRevenue() { 

        return quantitySold * unitPrice; 

    }

    public String getBranchName() { 

        return branchName; 

    }

}

public class WithStream {

    public static void main(String[] args) {

        // Sales records of the same product across different regional branches (with realistic branch-specific pricing)

        List<SaleRecord> salesRecords = Arrays.asList(

            new SaleRecord("Hyderabad Branch", 15, 1000.0),

            new SaleRecord("Vijayawada Branch", 8, 1020.0),

            new SaleRecord("Nellore Branch", 22, 990.0),

            new SaleRecord("Bengaluru Branch", 5, 1050.0)

        );

        System.out.println("=== WITH STREAMS PERSPECTIVE (Declarative Pipeline) ===");

        // PIPELINE A: FILTER -> MAP -> REDUCE (Total Revenue)

        double totalRevenue = salesRecords.stream()

            .filter(s -> s.getQuantitySold() > 10)                    // 1. FILTER (> 10 units)

            .map(SaleRecord::getTotalItemRevenue)                     // 2. MAP (Transform to revenue)

            .reduce(0.0, (subtotal, revenue) -> subtotal + revenue);  // 3. REDUCE (Sum up)

        // PIPELINE B: FILTER -> MAP -> COLLECT (Branch Names List)

        List<String> branchNames = salesRecords.stream()

            .filter(s -> s.getQuantitySold() > 10)                    // 1. FILTER (> 10 units)

            .map(SaleRecord::getBranchName)                           // 2. MAP (Extract branch name)

            .collect(Collectors.toList());                            // 4. COLLECT into a List

        System.out.println("Total Revenue from High-Volume Branches: INR " + totalRevenue);

        System.out.println("Qualifying Branches: " + branchNames);

    }

}