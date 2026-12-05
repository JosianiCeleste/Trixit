package Trixit;

public class TrapTile extends Tile {
    public TrapTile(int id, boolean activated, int position, String symbol, String label) {
        super(id, activated, position, symbol, label);
    }

    @Override
    protected void applyEffect(Player player) {
        player.getScore().addPoints(-5);
    }
}