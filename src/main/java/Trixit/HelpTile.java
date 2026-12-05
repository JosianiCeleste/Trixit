package Trixit;

public class HelpTile extends Tile{
    public HelpTile(int id, boolean activated, int position, String symbol, String label)
    {
        super(id, activated, position, symbol, label);
    }
    @Override
    protected void applyEffect(Player player) {
        player.addCard(HelpCard.random());
    }
}
