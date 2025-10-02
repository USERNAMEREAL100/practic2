public class Automation {
    private String name;        
    private String conditions;   
    private String actions;      
    private String status;       

    public Automation(String name, String conditions, String actions, String status) {
        this.name = name;
        this.conditions = conditions;
        this.actions = actions;
        this.status = status;
    }

    public void activate() {}

    public void deactivate() {}

    public String toString() {
        return "Automation{name='" + name + "', conditions='" + conditions + 
               "', actions='" + actions + "', status='" + status + "'}";
    }
}