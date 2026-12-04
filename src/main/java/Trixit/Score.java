package Trixit;

public class Score {
    private int currentPoints;

    //region Getters e Setters
    public int getCurrentPoints() {
        return currentPoints;
    }

    public void setCurrentPoints(int currentPoints) {
        this.currentPoints = currentPoints;
    }
    //endregion

    public void addPoints(int points) {
        currentPoints += points;
        maxHistorialScore = Math.max(maxHistorialScore, currentPoints);
    }
}
