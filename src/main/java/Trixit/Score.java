package Trixit;

public class Score {
    private int matchTotal;

    public int getMatchTotal() {
        return matchTotal;
    }

    /** A pontuação nunca pode ficar abaixo de zero. */
    public void add(int points) {
        matchTotal = Math.max(0, matchTotal + points);
    }

    public void subtract(int points) {
        add(-points);
    }
}
