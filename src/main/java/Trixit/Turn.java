package Trixit;

public class Turn {
    private final Player currentPlayer;
    private int movesRemaining;
    private boolean diceRolled;
    private boolean voluntaryCardUsed;

    public Turn(Player currentPlayer) {
        this.currentPlayer = currentPlayer;
    }

    public Player getCurrentPlayer() {
        return currentPlayer;
    }

    public int getMovesRemaining() {
        return movesRemaining;
    }

    public boolean isDiceRolled() {
        return diceRolled;
    }

    public boolean isVoluntaryCardUsed() {
        return voluntaryCardUsed;
    }

    void roll(int moves) {
        movesRemaining = moves;
        diceRolled = true;
    }

    void spendMovement() {
        movesRemaining = 0;
    }

    void useVoluntaryCard() {
        voluntaryCardUsed = true;
    }
}