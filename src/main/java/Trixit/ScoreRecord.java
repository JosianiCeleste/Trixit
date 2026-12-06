package Trixit;

public class ScoreRecord {
    private int cumulativeScore;
    private int highestCumulativeScore;
    private int highScore;

    public int getCumulativeScore() {
        return cumulativeScore;
    }

    public int getHighestCumulativeScore() {
        return highestCumulativeScore;
    }

    public int getHighScore() {
        return highScore;
    }

    public void recordMatch(Score score) {
        int points = score.getMatchTotal();

        cumulativeScore += points;
        highestCumulativeScore = Math.max(highestCumulativeScore, cumulativeScore);
        highScore = Math.max(highScore, points);
    }
}