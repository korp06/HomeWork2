package GameCauCa;

public enum Rank {
    NGUOIMOI("Nguoi moi", 0),
    CHUYENNGHIEP("Chuyen nghiep", 1000),
    LAUNAM("Lau nam", 5000),
    VUACAU("Vua cau", 20000),
    THANHCAU("Thanh cau", 100000);
    
    private String title;
    private int minScore;

    private Rank(String title, int minScore) {
        this.title = title;
        this.minScore = minScore;
    }

    public String getTitle() {
        return title;
    }

    public int getMinScore() {
        return minScore;
    }
    
    public static Rank getRankByScore(int score) {
        Rank current = NGUOIMOI;
        for (Rank r : Rank.values()) {
            if (score >= r.minScore) {
                current = r;
            }
        }
        return current;
    }
}
