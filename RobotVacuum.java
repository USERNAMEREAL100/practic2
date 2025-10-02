public class RobotVacuum {
    private int batteryLevel;     
    private String mode;         
    private String status;        
    private String map;           

    public RobotVacuum(int batteryLevel, String mode, String status, String map) {
        this.batteryLevel = batteryLevel;
        this.mode = mode;
        this.status = status;
        this.map = map;
    }

    public void startCleaning() {}

    public void returnToDock() {}

    public String toString() {
        return "RobotVacuum{batteryLevel=" + batteryLevel + ", mode='" + mode + 
               "', status='" + status + "', map='" + map + "'}";
    }
}