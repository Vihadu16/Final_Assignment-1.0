import java.util.List;

public class BillCalculator {

    private static final double INSPECTION_FEE = 800.0;
    private static final double DISCOUNT_LIMIT = 25000.0;
    private static final double DISCOUNT_RATE = 0.10;

    /**
     * Calculate the final bill.
     *
     * @param devices one list of services charge per device
     * @return the final total after any discount
     */

    public static double calculateBill(List<List<Double>> devices){
        double total = 0;

        for (List<Double> services : devices ){
            total += INSPECTION_FEE;
            for (double charge : services){
                total += charge;
            }
        }
        double discount = 0;
        if (total > DISCOUNT_LIMIT){
            discount = total * DISCOUNT_RATE;
        }

        return total - discount;
    }

    public static void main(String[] args){

        System.out.println(calculateBill(List.of(List.of(5000.0))));

        System.out.println(calculateBill(List.of(List.of(24200.0))));

        System.out.println(calculateBill(List.of(List.of(24201.0))));

        System.out.println(calculateBill(List.of(List.of(15000.0), List.of(12000.0))));
    }
}