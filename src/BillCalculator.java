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

    public static double calculateSubtotal(List<Device> devices){
        double total = 0;

        for (Device device : devices ){
            total += INSPECTION_FEE;
            for (Service service : device.getServices()){
                total += service.getCharge();
            }
        }
        return total;
    }

        /** 10% of the subtotal if it is strictly above LKR 25,000, else 0. */

        public static double calculateDiscount(double subtotal) {
            if (subtotal > DISCOUNT_LIMIT){
                return subtotal > DISCOUNT_LIMIT ? subtotal * DISCOUNT_RATE : 0;
            }
            return 0;
        }

        public static double calculateFinalBill(List<Device> devices){
            double subtotal = calculateSubtotal(devices);
            return subtotal - calculateDiscount(subtotal);
        }
    }