public class problem2 {
    public static void main(String[] args) {
        SmartDevice tv = new SmartDevice("Samsung", true);
        Hub<SmartDevice> smartHub = new Hub<>();
        smartHub.storeDevice(tv);
        smartHub.statusReport();
        smartHub = null;
        System.out.println("Device still exists: " + tv);
        SmartDevice tv1 = new SmartDevice("LG", false);
        Hub<SmartDevice> smartHub1 = new Hub<>();
        smartHub1.storeDevice(tv1);
        smartHub1.statusReport();
        smartHub1 = null;
        System.out.println("Device still exists: " + tv1);
    }
}