package Trixit;

public class StarTile extends Tile {
    public StarTile(int id, boolean activated, int position, String symbol, String label) {
        super(id, activated, position, symbol, label);
    }

    @Override
    protected void applyEffect(Player player) {
        player.getScore().addPoints(10);
    }
}