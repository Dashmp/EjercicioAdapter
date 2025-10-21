public class UsbCDevice {
    private double powerRequired;

    public UsbCDevice(double powerRequired) {
        this.powerRequired = powerRequired;
    }

    public double getPowerRequired() {
        return powerRequired;
    }

    public boolean connect(UsbCPort port) {
        System.out.println("Intentando conectar al puerto USB-C...");
        double suppliedPower = port.supplyPower();
        System.out.println("Potencia entregada: " + suppliedPower + "W | Potencia requerida: " + powerRequired + "W");

        if (suppliedPower >= powerRequired) {
            System.out.println("✅ Conexión exitosa: el dispositivo está cargando.\n");
            return true;
        } else {
            System.out.println("❌ Conexión fallida: potencia insuficiente.\n");
            return false;
        }
    }
}
