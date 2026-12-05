public enum JobStatus {

    RECIVED("Recived"),
    IN_PROGRESS("In Progress"),
    REDY_FOR_COLLECTION("Redy for Collection"),
    COLLECTED("Collected");

    private final String label;

    JobStatus(String label){
        this.label = label;
    }

    @Override
    public String toString(){
        return label;
    }
}
