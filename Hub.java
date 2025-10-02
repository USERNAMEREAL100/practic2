public class Hub {
    private String ipAddress;  
    private String protocol;   
    private String status;     
    private String log;        

    public Hub(String ipAddress, String protocol, String status, String log) {
        this.ipAddress = ipAddress;
        this.protocol = protocol;
        this.status = status;
        this.log = log;
    }

    public void restart() {}

    public void updateLog(String entry) {}

    public String toString() {
        return "Hub{ipAddress='" + ipAddress + "', protocol='" + protocol + 
               "', status='" + status + "', log='" + log + "'}";
    }
}