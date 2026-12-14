/** The administrator's menu and its six functions. */
public class AdminMenu {

    private final DataStore store;
    private final InputHelper in;

    public AdminMenu(DataStore store, InputHelper in) {
        this.store = store;
        this.in = in;
    }

    public void run() {
        boolean loggedIn = true;
        while (loggedIn) {
            System.out.println("\n=== ADMINISTRATOR MENU ===");
            System.out.println("1. Add repair service");
            System.out.println("2. Modify repair service");
            System.out.println("3. Remove repair service");
            System.out.println("4. View all repair jobs");
            System.out.println("5. Update job status");
            System.out.println("6. Search job by job number");
            System.out.println("7. Logout");

            switch (in.readInt("Choose an option: ", 1, 7)) {
                case 1 -> addService();
                case 2 -> modifyService();
                case 3 -> removeService();
                case 4 -> viewAllJobs();
                case 5 -> updateJobStatus();
                case 6 -> searchJob();
                case 7 -> loggedIn = false;
            }
        }
    }

    private void listServices() {
        System.out.println("\n--- Repair services ---");
        for (Service service : store.services) {
            System.out.println(service);
        }
    }

    private void addService() {
        String name = in.readString("Service name: ", 50);
        double charge = in.readAmount("Service charge (LKR): ");
        int days = in.readInt("Estimated repair days (1-30): ", 1, 30);
        store.addService(name, charge, days);
        System.out.println("Service added.");
    }

    private void modifyService() {
        listServices();
        int id = in.readInt("Enter service ID to modify: ", 1, Integer.MAX_VALUE);
        Service service = store.findServicesByID(id);
        if (service == null) {
            System.out.println("No service found with ID " + id + ".");
            return;
        }
        service.setName(in.readString("New name: ", 50));
        service.setCharge(in.readAmount("New charge (LKR): "));
        service.setEstimatedDays(in.readInt("New estimated days (1-30): ", 1, 30));
        System.out.println("Service updated.");
    }

    private void removeService() {
        listServices();
        int id = in.readInt("Enter service ID to remove: ", 1, Integer.MAX_VALUE);
        Service service = store.findServicesByID(id);
        if (service == null) {
            System.out.println("No service found with ID " + id + ".");
            return;
        }
        if (in.readYesNo("Remove \"" + service.getName() + "\"?")) {
            store.services.remove(service);
            System.out.println("Service removed.");
        } else {
            System.out.println("Cancelled.");
        }
    }

    private void viewAllJobs() {
        if (store.jobs.isEmpty()) {
            System.out.println("No repair jobs have been booked yet.");
            return;
        }
        for (RepairJob job : store.jobs) {
            System.out.println("\n" + job.getSummary());
        }
    }

    private void updateJobStatus() {
        int number = in.readInt("Enter job number: ", 1, Integer.MAX_VALUE);
        RepairJob job = store.findJobNumber(number);
        if (job == null) {
            System.out.println("No job found with number " + number + ".");
            return;
        }
        System.out.println("Current status: " + job.getStatus());
        JobStatus[] options = JobStatus.values();
        for (int i = 0; i < options.length; i++) {
            System.out.println((i + 1) + ". " + options[i]);
        }
        int choice = in.readInt("Choose new status: ", 1, options.length);
        job.setStatus(options[choice - 1]);
        System.out.println("Status updated to: " + job.getStatus());
    }

    private void searchJob() {
        int number = in.readInt("Enter job number: ", 1, Integer.MAX_VALUE);
        RepairJob job = store.findJobNumber(number);
        if (job == null) {
            System.out.println("No job found with number " + number + ".");
        } else {
            System.out.println("\n" + job.getSummary());
        }
    }
}