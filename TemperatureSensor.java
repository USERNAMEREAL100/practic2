public class TemperatureSensor {
    private String coverageArea;
    private double accuracy;     
    private String range;        
    private String location;     

    public TemperatureSensor(String coverageArea, double accuracy, String range, String location) {
        this.coverageArea = coverageArea;
        this.accuracy = accuracy;
        this.range = range;
        this.location = location;
    }

    public void calibrate() {}

    public void reset() {}

    public String toString() {
        return "TemperatureSensor{coverageArea='" + coverageArea + "', accuracy=" + accuracy + 
               ", range='" + range + "', location='" + location + "'}";
    }
}