class PC {
    String cpu; // required 
    String ram;
    String gpu;
    String storage;
    Boolean wifi;
    Boolean bluetooth;
    private PC(Builder b) {
        this.cpu = b.cpu;
        this.ram = b.ram;
        this.gpu = b.gpu;
        this.storage = b.storage;
        this.wifi = b.wifi;
        this.bluetooth = b.bluetooth;
    }
    public void describe() {
        System.out.println("CPU: " + cpu
            + ", RAM: " + ram
            + ", GPU: " + gpu
            + ", Storage: " + storage
            + ", WiFi: " + wifi
            + ", Bluetooth: " + bluetooth);
    }
    public static class Builder {
        // required
        String cpu;
        String ram;
        String gpu = "Integrated";
        String storage = "256GB";
        Boolean wifi = false;
        Boolean bluetooth = false;
        // constructor fo required fields
        Builder(String cpu,String ram) {
            this.cpu = cpu;
            this.ram = ram;
        }
        // methods
        Builder gpu(String gpu) {
            this.gpu = gpu;
            return this;
        }
        Builder storage(String storage) {
            this.storage = storage;
            return this;
        }
        Builder wifi(Boolean wifi) {
            this.wifi = wifi;
            return this;
        }
        Builder bluetooth(Boolean bluetooth) {
            this.bluetooth = bluetooth;
            return this;
        }
        PC build() {
            // new PC with "this" passed inside constructor
            return new PC(this);
        }
    }
}
public class Computer {
    public static void main(String[] args) {
        PC p1 = new PC.Builder("i5","32GB")
                        .wifi(true)
                        .bluetooth(true)
                        .build();
        p1.describe();
        PC p2 = new PC.Builder("i9","16GB").build();
        p2.describe();

    }
}
