/*
We have a list of sales records for a flagship product across different regional branches. We want to calculate the total sales revenue and gather the branch names for all branches where the quantity sold is below 100 units.
*/
/*
we have list of sales records for a flagship product across different regional branches.
we want to calculate total revene and gether the names for all branches where quantity sold is below 100 units.
*/

/*
we have list of sales records for flagship product across different regional branches.
we want to calculate total revene.
gether the names for all branches.
where quantity sold is below 100 units.
*/

import java.util.Arrays;
import java.util.List;

class SalesRecords {
    private String branchName;
    private int soldQuantity;
    private int unitPrice;

    public SalesRecords(
        String branchName,
        int soldQuantity,
        int unitPrice
    ){
        /// assign value to sales records, with encapsulation
        this.branchName = branchName;
        this.soldQuantity = soldQuantity;
        this.unitPrice = unitPrice;       /* this used to avoid name-conflicts(name collisions).*/
    }

    public String getBranchName(){
        return this.branchName;
    }

    public int getSoldQuantity(){
        return this.soldQuantity;
    }

    public int getUnitPrice(){
        return this.unitPrice;
    }

    public int getTotalRevenue(){
        return soldQuantity * unitPrice;
    }
}

public class TenUnitsProblem {
    public static void main(String []args){
        List<SalesRecords> salesRecords = Arrays.asList(
            new SalesRecords("Hyderabad branch" ,1000, 10_0_0_0_0),
            new SalesRecords("Banguolore branch", 500, 10_0_0_0_0),
            new SalesRecords("Vijaywada branch", 100, 10_0_0_0_0),
            new SalesRecords("New Delhi", 90, 10_0_0_0_0),
            new SalesRecords("Amaravathi", 96,10_0_0_0_0)
        );

        /// pipeline 1 : display only total revenve of below 100 branches
        int totalRevenue = salesRecords.stream()
        .filter(records->records.getSoldQuantity()<100)
        .map(SalesRecords::getTotalRevenue)
        .reduce(0, (subtotal, revenue) -> subtotal+revenue);

        System.out.println("TotalRevenue : "+totalRevenue);
        
        /// [TODO] ::: One pipeline created only pipeline2 need to finish code.
    }
}
