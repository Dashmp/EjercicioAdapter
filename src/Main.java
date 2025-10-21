public class Main {
    public static void main(String[] args) {
        UsbCDevice smartphone = new UsbCDevice(15);

        LightningCharger oldCharger = new LightningCharger(20);

        LightningToUsbCAdapter adapter = new LightningToUsbCAdapter(oldCharger);

        smartphone.connect(adapter);
    }
}
