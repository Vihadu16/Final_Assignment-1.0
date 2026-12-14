import java.util.ArrayList;
import java.util.List;

public class CustomerMenu {

    private final DataStore store;
    private final InputHelper in;
    private final Customer customer;

    public CustomerMenu(DataStore store, InputHelper in, Customer customer){
        this.store = store;
        this.in = in;
        this.customer = customer;
    }

    public void run(){
        boolean loggedIn = true;
        while (loggedIn){
            System.out.println("\n=== CUSTOMER MENU ===");
            System.out.println("1. View repair services");
            System.out.println("2. Book a repair");
            System.out.println("3. Check job status");
            System.out.println("4. Logout");

            switch (in.readInt("Choose an option: ", 1, 4)){
                case 1 -> listServices();
                case 2 -> bookRepair();
                case 3 -> checkStatus();
                case 4 -> loggedIn = false;
            }
        }
    }

    private void listServices(){
        System.out.println("\n--- Available repair services ---");
        if (store.services.isEmpty()){
            System.out.println("No services are avilable at the moment.");
            return;
        }
        for (Service service : store.services){
            System.out.println(service);
        }
    }

    /** Builds a draft booking, which only becomes a job when confirmed. */
    private void bookRepair(){
        if (store.services.isEmpty()){
            System.out.println("Sorry, no services are availble to book.");
            return;
        }

        List<Device> draft = new ArrayList<>();
        addDevice(draft);

        boolean editing = true;
        while (editing){
            System.out.println("\n--- BOOKING MENU ---");
            System.out.println("1. Add another device");
            System.out.println("2. Add a service to a device");
            System.out.println("3. Remove a service from a device");
            System.out.println("4. Remove a device");
            System.out.println("5. View current bill");
            System.out.println("6. Confirm booking");
            System.out.println("7. Cancel booking");

            switch (in.readInt("Choose an option: ",1, 7)){
                case 1 -> addDevice(draft);
                case 2 -> {
                    Device device = selectDevice(draft);
                    if (device != null){
                        addServiceTo(device);
                    }
                }
                case 3 -> removeServiceFromDevice(draft);
                case 4 -> {
                    Device device = selectDevice(draft);
                    if (device != null) addServiceTo(device);
                }
                case 5 -> printBill(draft);
                case 6 -> editing = !confirmBooking(draft);
                case 7 -> {
                    if (in.readYesNo("Cancel this booking?")){
                        System.out.println("Booking cancelled.");
                        editing = false;
                    }
                }
            }
        }
    }

    private void addDevice(List<Device> draft){
        String description = in.readString("Device (e.g. Samsung A54 phone): ", 50);
        Device device = new Device(description);

        while (in.readYesNo("Add another service to this device?")){
            addServiceTo(device);
        }
        while (in.readYesNo("Add another service to this device?")){
            addServiceTo(device);
        }
        draft.add(device);
    }

    /** Returns true if a  service was a added. */
    private boolean addServiceTo(Device device){
        listServices();
        int id = in.readInt("Enter service ID to add: ",1,Integer.MAX_VALUE);
        Service service = store.findServicesByID(id);

        if (service == null){
            System.out.println("No service found with ID " + id + ".");
            return false;
        }
        if (device.getServices().contains(service)){
            System.out.println("That service is alredy selcted for this device.");
            return false;
        }
        device.addService(service);
        System.out.println("Added: " + service.getName());
        return true;
    }

    private void removeServiceFromDevice(List<Device> draft) {
        Device device = selectDevice(draft);
        if (device == null) return;

        List<Service> current = device.getServices();
        if (current.isEmpty()){
            System.out.println("This device has no services to remove.");
            return;
        }
        for (int i = 0; i < current.size(); i++){
            System.out.println((i + 1) + "." + current.get(i).getName());
        }
        int choice = in.readInt("Choose service to remove: ", 1, current.size());
        device.removeService(current.get(choice - 1));
        System.out.println("Service removed.");
    }
    /** Lets the customer pick a device from the draft. Returns null if none. */
    private Device selectDevice(List<Device> draft){
        if (draft.isEmpty()){
            System.out.println("There are no device in this booking.");
            return null;
        }
        for (int i = 0; i < draft.size(); i++){
            System.out.println((i + 1) + "." + draft.get(i).getDescription());
        }
        int choice = in.readInt("Choose device: ", 1, draft.size());
        return draft.get(choice - 1);
    }

    private void printBill(List<Device> draft){
        System.out.println("\n--- Bill ----");
        int number = 1;
        for (Device device : draft){
            System.out.printf("Device %d: %s%n", number++, device.getDescription());
            System.out.printf("   %-30s LKR %,10.2f%n", "Inspection fee", BillCalculator.INSPECTION_FEE);
            for (Service service : device.getServices()){
                System.out.printf("   %-30s LKR %,10.2f%n", service.getName(), service.getCharge());
            }
        }
        double subtotal = BillCalculator.calculateSubtotal(draft);
        double discount = BillCalculator.calculateDiscount(subtotal);
        System.out.printf("%nSubtotal:          LKR %,10.2f%n", subtotal);
        System.out.printf("Discount (10%%): LKR %,10.2f%n", discount);
        System.out.printf("TOTAL TO PAY:   LKR %,10.2f%n", BillCalculator.calculateFinalBill(draft));
    }
    /** Returns true if the booking was confirmed and saved. */
    private boolean confirmBooking(List<Device> draft){
        if (draft.isEmpty()){
            System.out.println("Add at the least one device before confirming.");
            return false;
        }
        for (Device device : draft){
            if (device.getServices().isEmpty()){
                System.out.println("\"" + device.getDescription() +"\" has no services. Add one or remove the device.");
                return false;
            }
        }
        printBill(draft);
        if (!in.readYesNo("Confirm this booking?")){
            return false;
        }
        RepairJob job = new RepairJob(customer, draft);
        store.jobs.add(job);
        System.out.println("\n Booking confirmed! Your job number is " + job.getNextJobNumber());
        System.out.println("keep this number to check your repair status.");
        return true;
    }

    private void checkStatus(){
        int number = in.readInt("Enter your job number: ",1, Integer.MAX_VALUE);
        RepairJob job = store.findJobNumber(number);

        //Same message whether the job missing or belongs to some else

        if (job == null || !job.getCustomer().getUsername().equals(customer.getUsername())){
            System.out.println("No job found with that number on your account." + number + ".");
            return;
        }
        System.out.println("\n" + job.getSummary());
    }

}
