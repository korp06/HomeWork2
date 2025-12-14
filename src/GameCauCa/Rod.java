package GameCauCa;

import java.io.Serializable;

public class Rod implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String name;
    private int strengthBonus;
    private int chanceBonus;
    private int price;
    private int requiredLevel;

    public Rod(String name, int strengthBonus, int chanceBonus,int price, int requiredLevel) {
        this.name = name;
        this.strengthBonus = strengthBonus;
        this.chanceBonus = chanceBonus;
        this.price = price;
        this.requiredLevel = requiredLevel;
    }
    
    public String getName() {
        return name;
    }

    public int getStrengthBonus() {
        return strengthBonus;
    }

    public int getPrice() {
        return price;
    }

    public int getRequiredLevel() {
        return requiredLevel;
    }

    public int getChanceBonus() {
        return chanceBonus;
    }
}
