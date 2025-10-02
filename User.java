public class User {
    private String name;         
    private String role;          
    private String contactInfo;   
    private String profileSettings; 
    private int accessLevel;      

    public User(String name, String role, String contactInfo, String profileSettings, int accessLevel) {
        this.name = name;                
        this.role = role;
        this.contactInfo = contactInfo;
        this.profileSettings = profileSettings;
        this.accessLevel = accessLevel;
    }

    public void updateProfile() {
    }

    public void changeAccessLevel(int level) {
    }

    public String toString() {
        return "User{name='" + name + "', role='" + role + "', contactInfo='" + contactInfo +
               "', profileSettings='" + profileSettings + "', accessLevel=" + accessLevel + "}";
    }
}