package Practice;

public class Student {
    String id, name;
    double score, bonus;

    public Student(String id, String name, double score, double bonus) {
        this.id = id;
        this.name = name;
        this.score = score;
        this.bonus = bonus;
    }
    
    public double getFinalScore() {
        return (this.score + this.bonus);
    }
    
    public static void schoolInfo() {
        System.out.println("Truong Dai hoc FPT");
    }
}
