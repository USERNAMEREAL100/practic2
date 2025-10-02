public class SmartLamp {
    private String lightColor; 
    private int brightness;    
    private String status;     
    private int power;         

    public SmartLamp(String lightColor, int brightness, String status, int power) {
        this.lightColor = lightColor;
        this.brightness = brightness;
        this.status = status;
        this.power = power;
    }

    public void turnOn() {}

    public void turnOff() {}

    public String toString() {
        return "SmartLamp{lightColor='" + lightColor + "', brightness=" + brightness + 
               ", status='" + status + "', power=" + power + "}";
    }
}