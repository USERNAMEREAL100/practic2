public class Camera {
    private int viewingAngle;  
    private boolean nightMode; 
    private String storageMode; 

    public Camera(int viewingAngle, boolean nightMode, String storageMode) {
        this.viewingAngle = viewingAngle;
        this.nightMode = nightMode;
        this.storageMode = storageMode;
    }

    public void turnOn() {}

    public void turnOff() {}

    public String toString() {
        return "Camera{viewingAngle=" + viewingAngle + ", nightMode=" + nightMode + 
               ", storageMode='" + storageMode + "'}";
    }
}