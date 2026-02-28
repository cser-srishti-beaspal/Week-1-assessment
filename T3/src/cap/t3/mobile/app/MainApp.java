package cap.t3.mobile.app;

public class MainApp {

    public static void main(String[] args) {

        // Hardcoded values
        int initialBattery = 50;
        int chargeAmount = 30;
        int usageAmount = 20;

        MobilePhone phone = new MobilePhone(initialBattery);

        phone.charge(chargeAmount);
        phone.use(usageAmount);

        phone.display();
    }
}