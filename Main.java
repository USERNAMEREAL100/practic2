public class Main {
    public static void main(String[] args) {
        // 1. Користувач
        User user = new User("Volodar", "Admin", "pdanilo@gmail.com", "Dark mode", 5);
        
        // 2. Гість
        Guest guest = new Guest("Guest", "24h", "View", "Active");
        
        // 3. Хаб
        Hub hub = new Hub("192.168.1.1", "MQTT", "Online", "Log initialized");
        
        // 4. Мобільний додаток
        MobileApp app = new MobileApp("1.2.3", "Custom", true, "Android, iOS");
        
        // 5. Сенсор руху
        MotionSensor motionSensor = new MotionSensor(5, "Living Room", "Active", 10);
        
        // 6. Датчик температури
        TemperatureSensor tempSensor = new TemperatureSensor("Kitchen", 0.5, "0-50°C", "Kitchen");
        
        // 7. Термостат
        Thermostat thermostat = new Thermostat(22.5, "Heating", 21.0, "Active");
        
        // 8. Розумна лампа
        SmartLamp lamp = new SmartLamp("Warm White", 80, "On", 10);
        
        // 9. Розумна розетка
        SmartSocket socket = new SmartSocket(50, "On", 2000);
        
        // 10. Камера
        Camera camera = new Camera(120, true, "Cloud");
        
        // 11. Сигналізація
        Alarm alarm = new Alarm("Burglar", 100, "Active");
        
        // 12. Розумний замок
        SmartLock lock = new SmartLock("Fingerprint", "Locked", "Door opened at 08:00");
        
        // 13. Розумний холодильник
        SmartFridge fridge = new SmartFridge(4.0, "Milk, Eggs, Cheese", 2, "Closed");
        
        // 14. Робот-пилосос
        RobotVacuum vacuum = new RobotVacuum(80, "Auto", "Cleaning", "Living room map");
        
        // 15. Автоматизація
        Automation automation = new Automation("Night Mode", "22:00-06:00", "Turn off lights", "Active");

        System.out.println(user);
        System.out.println(guest);
        System.out.println(hub);
        System.out.println(app);
        System.out.println(motionSensor);
        System.out.println(tempSensor);
        System.out.println(thermostat);
        System.out.println(lamp);
        System.out.println(socket);
        System.out.println(camera);
        System.out.println(alarm);
        System.out.println(lock);
        System.out.println(fridge);
        System.out.println(vacuum);
        System.out.println(automation);
    }
}