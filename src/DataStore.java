import java.util.ArrayList;
import java.util.List;

/** Holds all in-memory data. Everything resets when the program stops. */

public class DataStore {

    public final List<Service> services = new ArrayList<>();
    public final List<Customer> customers = new ArrayList<>();
    public final List<RepairJob> jobs = new ArrayList<>();

    public DataStore(){
        loadSampleData();
    }

    private void loadSampleData() {
        services.add(new Service(1,"Screen replacement", 12000, 3));
        services.add(new Service(2, "Battery replacement", 4500, 1));
        services.add(new Service(3, "Charging port repair", 3500, 2));
        services.add(new Service(4, "Software reinstalltion", 2000, 1));
        services.add(new Service(5, "Back glass replacement", 6500, 3));
        services.add(new Service(6, "Camera repair", 7500, 3));
        services.add(new Service(7, "Speaker or microphone repair", 3000, 2));
        services.add(new Service(8, "Water damage cleaning", 5000, 4));

        customers.add(new Customer("nimal", "nimal123", "Nimal Perera"));
        customers.add(new Customer("kasuni", "kasuni123", "Kasuni Silva"));
        customers.add(new Customer("ruwan", "ruwan123", "Ruwan Fernando"));
    }

    private int nextServiceID = 9;    // sample services use 1 to 8

    public Service findServicesByID(int id){
        for (Service service : services){
            if (service.getId() == id){
                return service;
            }
        }
        return null;
    }

    public RepairJob findJobNumber(int jobNumber){
        for (RepairJob job : jobs){
            if (job.getNextJobNumber() == jobNumber){
                return job;
            }
        }
        return null;
    }

    public void addService(String name, double charge, int days){
        services.add(new Service(nextServiceID++, name, charge, days));
    }
}
