import java.util.List;

public class Main {
    public static void main(String[] args){
        DataStore store = new DataStore();

        Device phone = new Device("Samsung A54");
        phone.addService(store.services.get(0));  // screen, 12,000
        phone.addService(store.services.get(1));  // battery, 4,500

        Customer nimal = store.customers.get(0);
        RepairJob job = new RepairJob(nimal, List.of(phone));

        System.out.println("Job" + job.getNextJobNumber() + " bill: LKR " + job.getFinalBill());
    }
}