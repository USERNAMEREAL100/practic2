public class MobileApp {
    private String version;                
    private String profileSettings;         
    private boolean voiceAssistantIntegration; 
    private String supportedDevices;       

    public MobileApp(String version, String profileSettings, boolean voiceAssistantIntegration, String supportedDevices) {
        this.version = version;
        this.profileSettings = profileSettings;
        this.voiceAssistantIntegration = voiceAssistantIntegration;
        this.supportedDevices = supportedDevices;
    }

    public void updateApp() {}

    public void syncSettings() {}

    public String toString() {
        return "MobileApp{version='" + version + "', profileSettings='" + profileSettings + 
               "', voiceAssistantIntegration=" + voiceAssistantIntegration + 
               ", supportedDevices='" + supportedDevices + "'}";
    }
}