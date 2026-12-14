package comparison;

public class ProceduralBill {

    static final double INSPECTION_FEE = 800.0;   // 500 + (6 x 50)
    static final double DISCOUNT_LIMIT = 25000.0;
    static final double DISCOUNT_RATE = 0.10;

    /** device [i] holds the service charges for device i. */
    static double calculateSubtotal(double[][] devices){
        double total = 0;
        for (int i = 0; i < devices.length; i++){
            total += INSPECTION_FEE;
            for (int j = 0; j < devices[i].length; j++){
                total += devices[i][j];
            }
        }
        return total;
    }

    static double calculateDiscount(double subtotal){
        if (subtotal > DISCOUNT_LIMIT){
            return subtotal * DISCOUNT_RATE;
        }
        return 0;
    }

    static void printBill(double subtotal, double discount){
        System.out.printf("Subtotal: %,.2f%n", subtotal);
        System.out.printf("Discount: %,.2f%n", discount);
        System.out.printf("Final:       %,.2f%n", subtotal - discount);
    }

    public static void main(String[] args){
        double[][] devices = { {15000}, {12000} };

        double subtotal = calculateSubtotal(devices);
        double discount = calculateDiscount(subtotal);
        printBill(subtotal, discount);
    }
}
