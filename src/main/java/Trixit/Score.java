package Trixit;

public class Score {
    private int currentPoints;
    private int maxHistorialScore;
    private int matchTotal;
    public void addPoints(int points) {
        //‘Update’: para não ser inferior a 0
        currentPoints= Math.max(0, currentPoints + points);;
        maxHistorialScore = Math.max(maxHistorialScore, currentPoints);
    }

    //region Getters e Setters
    public int getCurrentPoints() {
        return currentPoints;
    public int getMatchTotal() {
        return matchTotal;
    }

    public void add(int points) {
        matchTotal += points;
    }
    //endregion

    public void subtract(int points) {
        matchTotal -= points;
    }
}
