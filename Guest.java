public class Guest {
    private String name;         
    private String accessDuration; 
    private String allowedActions;
    private String accessStatus;   

    public Guest(String name, String accessDuration, String allowedActions, String accessStatus) {
        this.name = name;
        this.accessDuration = accessDuration;
        this.allowedActions = allowedActions;
        this.accessStatus = accessStatus;
    }

    public void extendAccess() {}

    public void revokeAccess() {}

    public String toString() {
        return "Guest{name='" + name + "', accessDuration='" + accessDuration + 
               "', allowedActions='" + allowedActions + "', accessStatus='" + accessStatus + "'}";
    }
}