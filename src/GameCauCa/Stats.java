package GameCauCa;

import java.io.Serializable;

public class Stats implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private int baseStrength, baseEndurance, currentEndurance;

    public Stats() {
        this.baseStrength = 50;
        this.baseEndurance = 200;
        this.currentEndurance = baseEndurance;
    }
    
    //Sức mạnh
    public int getBaseStrength() {
        return baseStrength;
    }
    
    public void increaseStrength() {
        baseStrength += 10;
    }

    //Sức bền
    public int getBaseEndurance() {
        return baseEndurance;
    }

    public int getCurrentEndurance() {
        return currentEndurance;
    }
    
    public void increaseEndurance() {
        baseEndurance += 10;
        currentEndurance = baseEndurance;
    }
    
    public void consumeEndurance(int amount) {
        currentEndurance -= amount;
        if (currentEndurance < 0) {
            currentEndurance = 0;
        }
    }
    
    public void recoverEndurance(int amount) {
        currentEndurance += amount;
        if (currentEndurance > baseEndurance) {
            currentEndurance = baseEndurance;
        }
    }
    
    public void show(Rod rod) {
        System.out.println("\n--- Player Stats ---");
        System.out.println("--------------------");
        System.out.println("1. Suc manh: ");
        System.out.println("   Goc:           " + baseStrength);
        System.out.println("   Can cau bonus: " + rod.getStrengthBonus());
        System.out.println("   Total:         " + (baseStrength + rod.getStrengthBonus()));
        
        System.out.println("\n2. Suc ben: ");
        System.out.println("Hien tai:   " + currentEndurance);
        System.out.println("Max:        " + baseEndurance);
        System.out.println("--------------------");
    }
}
