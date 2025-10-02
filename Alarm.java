public class Alarm {
    private String alarmType; 
    private int volume;       
    private String status;    

    public Alarm(String alarmType, int volume, String status) {
        this.alarmType = alarmType;
        this.volume = volume;
        this.status = status;
    }

    public void activate() {}

    public void deactivate() {}

    public String toString() {
        return "Alarm{alarmType='" + alarmType + "', volume=" + volume + ", status='" + status + "'}";
    }
}