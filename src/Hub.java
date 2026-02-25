public class Hub<T> {
    private T device;
    public void storeDevice(T item) {
        this.device = item;
    }
    public T getDevice() {
        return device;
    }
    public void statusReport() {
        if (device != null) {
            System.out.println("Plugged Device -> " + device.toString());
        } else {
            System.out.println("No device plugged in ");
        }
    }
}