package Trixit;

public class NormalTile extends Tile {
    public NormalTile(int row, int column) {
        super(row, column);
    }

    @Override
    public String getSymbol() {
        return "·";
    }

    @Override
    public String getLabel() {
        return "Corredor";
    }

    @Override
    public void activateEffect(Player player, Game game) {
        // O corredor não altera o estado do jogador.
    }
}