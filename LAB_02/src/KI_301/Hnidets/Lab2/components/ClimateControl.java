package KI_301.Hnidets.Lab2.components;

// Клас, що імітує клімат-контроль
public class ClimateControl {
    private int targetTemperature;

    public ClimateControl(int initialTemp) {
        this.targetTemperature = initialTemp;
    }

    public void setTargetTemperature(int temp) {
        this.targetTemperature = temp;
    }

    public int getTargetTemperature() {
        return targetTemperature;
    }
}