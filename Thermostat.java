public class Thermostat {
    private double setTemperature; 
    private String mode;           
    private double currentTemperature; 
    private String status;         

    public Thermostat(double setTemperature, String mode, double currentTemperature, String status) {
        this.setTemperature = setTemperature;
        this.mode = mode;
        this.currentTemperature = currentTemperature;
        this.status = status;
    }

    public void changeMode(String newMode) {}

    public void setTemperature(double temperature) {}

    public String toString() {
        return "Thermostat{setTemperature=" + setTemperature + ", mode='" + mode + 
               "', currentTemperature=" + currentTemperature + ", status='" + status + "'}";
    }
}