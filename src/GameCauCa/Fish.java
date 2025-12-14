package GameCauCa;

public class Fish {
    private String name;
    private int weight;
    private int score;
    private int value;
    private int requiredStrength;

    public Fish(String name, int weight, int score) {
        this.name = name;
        this.weight = weight;
        this.score = score;
        this.value = score;
        this.requiredStrength = score;
    }

    
    public String getName() {
        return name;
    }
    
    public int getValue() {
        return value;
    }

    public int getScore() {
        return score;
    }

    public int getRequiredStrength() {
        return requiredStrength;
    }
}
