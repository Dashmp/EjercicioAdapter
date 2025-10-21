public class LightningCharger {
    private double outputPower;

    public LightningCharger(double outputPower) {
        this.outputPower = outputPower;
    }

    public double providePower() {
        System.out.println("⚡ Proporcionando potencia desde el cargador Lightning...");
        return outputPower;
    }
}
