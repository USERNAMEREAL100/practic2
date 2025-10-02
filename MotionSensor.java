public class MotionSensor {
    private int sensitivity;     
    private String coverageArea;  
    private String status;        
    private int powerConsumption; 

    public MotionSensor(int sensitivity, String coverageArea, String status, int powerConsumption) {
        this.sensitivity = sensitivity;
        this.coverageArea = coverageArea;
        this.status = status;
        this.powerConsumption = powerConsumption;
    }

    public void calibrate() {}

    public void reset() {}

    public String toString() {
        return "MotionSensor{sensitivity=" + sensitivity + ", coverageArea='" + coverageArea + 
               "', status='" + status + "', powerConsumption=" + powerConsumption + "}";
    }
}