package Trixit;

public class AttackTile extends Tile {
    public AttackTile(int row, int column) {
        super(row, column);
    }

    @Override
    public String getSymbol() {
        return "⚔";
    }

    @Override
    public String getLabel() {
        return "Ataque";
    }

    @Override
    protected void applyEffect(Player player, Game game) {
        game.reveal(AttackCard.random());
    }
}
