package Trixit;

public class Score {
    private int currentPoints;
    private int maxHistorialScore;

    //region Getters e Setters
    public int getCurrentPoints() {
        return currentPoints;
    }

    public void setCurrentPoints(int currentPoints) {
        this.currentPoints = currentPoints;
    }

    public int getMaxHistorialScore() {
        return maxHistorialScore;
    }

    public void setMaxHistorialScore(int maxHistorialScore) {
        this.maxHistorialScore = maxHistorialScore;
    }
    //endregion

    public void addPoints(int points) {
        currentPoints += points;
        maxHistorialScore = Math.max(maxHistorialScore, currentPoints);
    }
}
