import java.util.ArrayList;
import java.util.List;

public class Device {

    private final String description;
    private final List<Service> services = new ArrayList<>();

    public Device(String description){
        this.description = description;
    }

    public String getDescription() {return description; }

    public void addService(Service service) { services.add(service); }

    public void removeService(Service service) { services.remove(service); }

    /** Returns a copy so outside code cannot change the internal list */

    public List<Service> getServices(){
        return new ArrayList<>(services);
    }

}
