public class SmartFridge {
    private double temperature;   
    private String productList;   
    private int energyLevel;      
    private String doorStatus;    

    public SmartFridge(double temperature, String productList, int energyLevel, String doorStatus) {
        this.temperature = temperature;
        this.productList = productList;
        this.energyLevel = energyLevel;
        this.doorStatus = doorStatus;
    }

    public void setTemperature(double temp) {}

    public void updateProductList(String products) {}

    public String toString() {
        return "SmartFridge{temperature=" + temperature + ", productList='" + productList + 
               "', energyLevel=" + energyLevel + ", doorStatus='" + doorStatus + "'}";
    }
}