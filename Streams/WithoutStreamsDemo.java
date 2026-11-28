
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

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

public class WithoutStreamsDemo {

    public static void main(String[] args) {

        // Sales records of the same product across different regional branches (with realistic branch-specific pricing)

        List<SaleRecord> salesRecords = Arrays.asList(

            new SaleRecord("Hyderabad Branch", 15, 1000.0),

            new SaleRecord("Vijayawada Branch", 8, 1020.0),

            new SaleRecord("Nellore Branch", 22, 990.0),

            new SaleRecord("Bengaluru Branch", 5, 1050.0)

        );

        System.out.println("=== WITHOUT STREAMS PERSPECTIVE (Imperative Approach) ===");

        

        // Step 1: Manual filtering — creating a temporary box/list for high-volume branches (> 10 units)

        List<SaleRecord> filteredBox = new ArrayList<>();

        for (SaleRecord s : salesRecords) {

            if (s.getQuantitySold() > 10) {

                filteredBox.add(s);

            }

        }

        // Step 2 & 3: Manual reduction — looping again to sum up total revenue

        double totalRevenue = 0.0;

        for (SaleRecord s : filteredBox) {

            totalRevenue += s.getTotalItemRevenue();

        }

        // Step 4: Manual collection — looping again to gather branch names

        List<String> branchNames = new ArrayList<>();

        for (SaleRecord s : filteredBox) {

            branchNames.add(s.getBranchName());

        }

        System.out.println("Total Revenue from High-Volume Branches: INR " + totalRevenue);

        System.out.println("Qualifying Branches: " + branchNames);

    }

}

