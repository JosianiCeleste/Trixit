package Trixit;

public class Score {
    private int matchTotal;

    public int getMatchTotal() {
        return matchTotal;
    }

    public void add(int points) {
        matchTotal += points;
    }

    public void subtract(int points) {
        matchTotal -= points;
    }
}