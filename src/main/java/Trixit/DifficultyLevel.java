package Trixit;

public class DifficultyLevel {
    private final int unlockPoints;
    private final int rows;
    private final int columns;

    public DifficultyLevel(int unlockPoints, int rows, int columns) {
        this.unlockPoints = unlockPoints;
        this.rows = rows;
        this.columns = columns;
    }

    public int getUnlockPoints() {
        return unlockPoints;
    }

    public int getRows() {
        return rows;
    }

    public int getColumns() {
        return columns;
    }
}