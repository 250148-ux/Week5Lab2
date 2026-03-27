package SmartHomeHub;

public class SmartHomeTest {
    public static void main(String[] args){
        SmartDevice smartTV = new SmartDevice("Samsung", true);

        Hub<SmartDevice> hub = new Hub<>();
        hub.storeDevice(smartTV);

        hub.statusReport();

        System.out.println("Got back: " + hub.getDevice());
    }
}
