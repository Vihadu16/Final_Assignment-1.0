package comparison;

import java.util.ArrayList;
import java.util.List;

/** Object-oriented style: data and behaviour live together in classes. */
public class OopBill {

    /** Abstraction: any discount rule can be plugged in. */
    interface DiscountPolicy{
        double discountFor(double subtotal);
    }

    /** The current FixPoint rule: 10% when strictly above LKR 25,000. */
    static class TenPercentOverLimit implements DiscountPolicy {
        @Override
        public double discountFor(double subtotal){
            return subtotal > 25000.0 ? subtotal * 0.10 : 0;
        }
    }

    static class Device {
        private final List<Double> charges = new ArrayList<>();

        Device addService(double charge){
            charges.add(charge);
            return this;
        }

        double serviceTotal(){
            double sum = 0;
            for (double charge : charges){
                sum += charge;
            }
            return sum;
        }
    }

    static class Booking {
        private static final double INSPECTION_FEE = 800.0;
        private final List<Device> devices = new ArrayList<>();
        private final DiscountPolicy policy;

        Booking(DiscountPolicy policy){
            this.policy = policy;
        }

        void addDevice(Device device){
            devices.add(device);
        }

        double subtotal(){
            double total = 0;
            for (Device device : devices){
                total += INSPECTION_FEE + device.serviceTotal();
            }
            return total;
        }

        double discount(){
            return policy.discountFor(subtotal());
        }

        double finalbill(){
            return subtotal() - discount();
        }
    }

    public static void main (String[] args){
        Booking booking = new Booking(new TenPercentOverLimit());
        booking.addDevice(new Device().addService(15000));
        booking.addDevice(new Device().addService(12000));

        System.out.printf("Subtotal: %,.2f%n", booking.subtotal());
        System.out.printf("Discount: %,.2f%n", booking.discount());
        System.out.printf("Final:    %,.2f%n", booking.finalbill());
    }
}
