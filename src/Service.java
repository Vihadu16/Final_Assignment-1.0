public class Service {

    private final int id;
    private String name;
    private double charge;
    private int estimatedDays;

    public Service(int id, String name, double charge, int estimatedDays){
        this.id = id;
        this.name = name;
        this.charge = charge;
        this.estimatedDays = estimatedDays;
    }

    public int getId(){ return id;}
    public String getName() {return name;}
    public double getCharge() {return charge;}
    public int getEstimatedDays() {return estimatedDays;}

    public void setName(String name) {this.name = name; }
    public void setCharge(double charge) {this.charge = charge;}
    public void setEstimatedDays(int estimatedDays) {this.estimatedDays = estimatedDays;}

    @Override
    public String toString(){
        return String.format("%d. %-30s LKR %,10.2f (%d day(s))",
                id, name, charge, estimatedDays);
    }
}
