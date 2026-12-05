package Trixit;

public abstract class Tile {
    private final int row;
    private final int column;

    protected Tile(int row, int column) {
        this.row = row;
        this.column = column;
    }

    public int getRow() {
        return row;
    }

    public int getColumn() {
        return column;
    }

    public abstract String getSymbol();

    public abstract String getLabel();

    public abstract void activateEffect(Player player, Game game);
}