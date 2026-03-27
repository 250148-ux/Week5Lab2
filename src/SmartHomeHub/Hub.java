package SmartHomeHub;

public class Hub<T> {
    private T device;

    public void storeDevice(T item){
        this.device=item;
    }

    public T getDevice(){
        return device;
    }

    public void statusReport() {
        if (device == null) {
            System.out.println("No device plugged in.");
        } else {
            System.out.println("Device in hub -> " + device);
        }
    }
}
