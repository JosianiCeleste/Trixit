package Trixit;

public class AttackTile extends Tile{
    public AttackTile(int id, boolean activated, int position, String symbol, String label) {
        super(id, activated, position, symbol, label);
    }
    @Override
    protected void applyEffect(Player player) {
        player.addCard(AttackCard.random());
    }
}
