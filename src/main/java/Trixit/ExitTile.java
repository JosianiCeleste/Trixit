package Trixit;

public class ExitTile extends Tile {
    public ExitTile(int row, int column) {
        super(row, column);
    }

    @Override
    public String getSymbol() {
        return "E";
    }

    @Override
    public String getLabel() {
        return "Saída";
    }

    @Override
    protected void applyEffect(Player player, Game game) {
        game.finishAtExit(player);
    }
}
