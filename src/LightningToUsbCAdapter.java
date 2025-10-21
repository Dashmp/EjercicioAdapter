public class LightningToUsbCAdapter implements UsbCPort {
    private LightningCharger charger;

    public LightningToUsbCAdapter(LightningCharger charger) {
        this.charger = charger;
    }

    @Override
    public double supplyPower() {
        double power = charger.providePower();
        double convertedPower = power * 0.95; // ligera pérdida de energía al convertir
        System.out.println("🔄 Adaptando señal Lightning a USB-C (" + convertedPower + "W efectivos)");
        return convertedPower;
    }
}
