package Trixit;

public class StartTile extends Tile {
    public StartTile(int row, int column) {
        super(row, column);
    }

    @Override
    public String getSymbol() {
        return "S";
    }

    @Override
    public String getLabel() {
        return "Entrada";
    }

    @Override
    protected void applyEffect(Player player, Game game) {
        // A entrada não altera o estado do jogador.
    }
}
