import java.util.ArrayList;
import java.util.List;

/** A Confirmed repair booking with a job number, device, bill and status. */

public class RepairJob {

    private static int nextJobNumber = 1001;

    private final int jobNumber;
    private final Customer customer;
    private final List<Device> devices;
    private final double finalBill;
    private JobStatus status;

    public RepairJob(Customer customer, List<Device> devices){
        this.jobNumber = nextJobNumber++;
        this.customer = customer;
        this.devices = new ArrayList<>(devices);
        this.finalBill = BillCalculator.calculateFinalBill(this.devices);
        this.status = JobStatus.RECIVED;
    }

    public int getNextJobNumber() { return jobNumber; }
    public Customer getCustomer() { return customer; }
    public List<Device> getDevices() { return new ArrayList<>(devices); }
    public double getFinalBill() { return finalBill; }
    public JobStatus getStatus() { return status; }

    public void setStatus(JobStatus status) { this.status = status; }
}
