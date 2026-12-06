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
    public void activateEffect(Player player, Game game) {
        if (player.activate(this)) {
            player.getScore().add(10);
        }
    }

    @Override
    protected void applyEffect(Player player) {
        player.getScore().addPoints(10);
    }
}