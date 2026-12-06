package Trixit.Model;

/** Armazena as configurações de um nível de dificuldade. */
public class DifficultyLevel {
    private final int unlockPoints;
    private final int rows;
    private final int columns;

    /** Inicializa os parâmetros do nível. */
    public DifficultyLevel(int unlockPoints, int rows, int columns) {
        this.unlockPoints = unlockPoints;
        this.rows = rows;
        this.columns = columns;
    }

    /** Devolve os pontos necessários para desbloquear o nível. */
    public int getUnlockPoints() {
        return unlockPoints;
    }

    /** Devolve o número de linhas. */
    public int getRows() {
        return rows;
    }

    /** Devolve o número de colunas. */
    public int getColumns() {
        return columns;
    }
}