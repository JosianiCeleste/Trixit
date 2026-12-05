package Trixit;

public class Score {
    private int currentPoints;
    private int maxHistorialScore;

    public void addPoints(int points) {
        //‘Update’: para não ser inferior a 0
        currentPoints= Math.max(0, currentPoints + points);;
        maxHistorialScore = Math.max(maxHistorialScore, currentPoints);
    }

    //region Getters e Setters
    public int getCurrentPoints() {
        return currentPoints;
    }

    public void setCurrentPoints(int currentPoints) {
        this.currentPoints = currentPoints;
    }
    //endregion

}
