package KI_301.Hnidets.Lab2.components;

import KI_301.Hnidets.Lab2.enums.Gear; 

// Клас, що імітує трансмісію
public class Transmission {
    private Gear currentGear;

    public Transmission(Gear initialGear) {
        this.currentGear = initialGear;
    }

    public void setGear(Gear newGear) {
        this.currentGear = newGear;
    }

    public Gear getGear() {
        return currentGear;
    }
}