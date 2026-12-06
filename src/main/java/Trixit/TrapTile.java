package Trixit;

public class TrapTile extends Tile {
    public TrapTile(int row, int column) {
        super(row, column);
    }

    @Override
    public String getSymbol() {
        return "!";
    }

    @Override
    public String getLabel() {
        return "Armadilha";
    }

    @Override
    public void activateEffect(Player player, Game game) {
        player.getScore().subtract(5);
    }

    @Override
    protected void applyEffect(Player player) {
        player.getScore().addPoints(-5);
    }
}