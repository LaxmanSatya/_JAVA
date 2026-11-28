import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class SaleRecord {
    private String branchName;
    private int quantitySold;
    private double unitPrice;

    public SaleRecord(String branchName, int quantitySold, double unitPrice) {
        this.branchName = branchName;
        this.quantitySold = quantitySold;
        this.unitPrice = unitPrice;
    }

    public int getQuantitySold(){
        return quantitySold;
    }

    public double getTotalItemRevenue(){
        return quantitySold * unitPrice;
    }

    public String getBranchName(){
        return branchName;
    }
}


public class WithOutStm {
    public static void main(String[] args) {
        List<SaleRecord> saleRecord = Arrays.asList(
            new SaleRecord("Hyderabad Branch", 15, 1000.0),
            new SaleRecord("Vijayawada Branch", 8, 1020.0),
            new SaleRecord("Nellore Branch", 22, 990.0),
            new SaleRecord("Bengalururu",10,1000.0)
        );
        ArrayList
        Arrays
    }
}
