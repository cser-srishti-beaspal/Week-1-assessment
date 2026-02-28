package cap.t3.mobile.app;

public class MobilePhone {

    // Private data member (Encapsulation)
    private int battery;

    // Constructor
    public MobilePhone(int battery) {
        this.battery = battery;
    }

    // Method to charge battery
    public void charge(int amount) {
        battery += amount;
        if (battery > 100) {
            battery = 100;
        }
    }

    // Method to use battery
    public void use(int amount) {
        battery -= amount;
        if (battery < 0) {
            battery = 0;
        }
    }

    // Method to display battery
    public void display() {
        System.out.println("Battery Level: " + battery + "%");
    }
}