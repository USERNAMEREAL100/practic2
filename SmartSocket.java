public class SmartSocket {
    private int energyConsumption;  
    private String status;          
    private int maxLoad;            

    public SmartSocket(int energyConsumption, String status, int maxLoad) {
        this.energyConsumption = energyConsumption;
        this.status = status;
        this.maxLoad = maxLoad;
    }

    public void turnOn() {}

    public void turnOff() {}

    public String toString() {
        return "SmartSocket{energyConsumption=" + energyConsumption + ", status='" + status + 
               "', maxLoad=" + maxLoad + "}";
    }
}