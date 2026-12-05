import java.util.List;

public class Main {

    public static void main(String[] args){
        Customer nimal = new Customer("nimal", "nimal123", "Nimal Perera");

        Device phone = new Device("Samsung A54");
        phone.addService(new Service(1, "Screen replacement", 12000, 3));
        phone.addService(new Service(2, "Battery replacement",4500, 1));

        RepairJob job1 = new RepairJob(nimal, List.of(phone));
        System.out.println("Job " + job1.getNextJobNumber() + "bill: LKR" + job1.getFinalBill() + " (expected 17300.0)");

        Device tablet = new Device("iPad");
        tablet.addService(new Service(3, "Test service", 24201, 1));

        RepairJob job2 = new RepairJob(nimal, List.of(tablet));
        System.out.println("Job " + job2.getNextJobNumber() + " bill : LKR " + job2.getFinalBill() + " (expected 22500.9)");

        Device watch = new Device("Smart watch");
        watch.addService(new Service(4, "Test service", 24200, 1));

        RepairJob job3 = new RepairJob(nimal, List.of(watch));
        System.out.println("Job " + job3.getNextJobNumber() + "bill : LKR " + job3.getFinalBill() + "expected : 25000.0");
    }
}
