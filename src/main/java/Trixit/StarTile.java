package Trixit;

public class StarTile extends Tile {
    public StarTile(int row, int column) {
        super(row, column);
    }

    @Override
    public String getSymbol() {
        return "★";
    }

    @Override
    public String getLabel() {
        return "Estrela";
    }

    @Override
    protected void applyEffect(Player player, Game game) {
        player.getScore().add(10);
    }
}
