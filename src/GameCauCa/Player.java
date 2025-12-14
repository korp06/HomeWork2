package GameCauCa;

import GameCauCa.Stats;
import java.io.Serializable;

public class Player implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private int money;
    private int score;
    private int level;
    private int statPoints;
    
    private int bait;
    private Rod rod;
    private Stats stats;
    
    public void showStats() {
        stats.show(rod);
    }
    
    public Player() {
        money = 100;
        score = 0;
        level = 1;
        statPoints = 0;
        
        bait = 10;
        rod = new Rod("Can tre", 0, 0, 0, 1);  
        stats = new Stats();
    }

    public int getMoney() {
        return money;
    }

    public int getScore() {
        return score;
    }

    public int getLevel() {
        return level;
    }

    public int getStatPoints() {
        return statPoints;
    }

    public int getBait() {
        return bait;
    }

    public Rod getRod() {
        return rod;
    }

    public Stats getStats() {
        return stats;
    }

    public int getEffectiveStrength() {
        return stats.getBaseStrength() + rod.getStrengthBonus();
    }
    
    public boolean useBait() {
        if (bait > 0) {
            bait--;
            return true;
        }
        return false;
    }
    
    public void addBait(int amount) {
        bait += amount;
    }

    public void setRod(Rod rod) {
        this.rod = rod;
    }
    
    public void addFish(Fish fish) {
        score += fish.getScore();
        money += fish.getValue();
        checkLevelUp();
    }
    
    private void checkLevelUp() {
        int newLevel = score / 1000 + 1;
        if (newLevel > level) {
            int gained = 5;
            level = newLevel;
            statPoints += gained;
            System.out.println("LEVEL UP! Level " + level);
            System.out.println("Gained " + gained + " stat point(s)");
        }
    }
    
    public boolean spendMoney(int amount) {
        if (money >= amount) {
            money -= amount;
            return true;
        }
        return false;
    }
    
    public boolean useStatPoint() {
        if (statPoints > 0) {
            statPoints--;
            return true;
        }
        return false;
    }
}
