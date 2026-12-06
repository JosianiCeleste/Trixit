package Trixit;

public class HelpTile extends Tile {
    public HelpTile(int row, int column) {
        super(row, column);
    }

    @Override
    public String getSymbol() {
        return "+";
    }

    @Override
    public String getLabel() {
        return "Ajuda";
    }

    @Override
    protected void applyEffect(Player player, Game game) {
        game.reveal(HelpCard.random());
    }
}
