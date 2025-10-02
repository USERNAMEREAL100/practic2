public class SmartLock {
    private String authenticationMethod; 
    private String status;               
    private String accessHistory;        

    public SmartLock(String authenticationMethod, String status, String accessHistory) {
        this.authenticationMethod = authenticationMethod;
        this.status = status;
        this.accessHistory = accessHistory;
    }

    public void lock() {}

    public void unlock() {}

    public String toString() {
        return "SmartLock{authenticationMethod='" + authenticationMethod + "', status='" + status + 
               "', accessHistory='" + accessHistory + "'}";
    }
}