package Trixit;

public class ExitTile extends Tile{
    public ExitTile(int id, boolean activated, int position, String symbol, String label) {
        super(id, activated, position, symbol, label);
    }

    @Override
    protected void applyEffect(Player player) {
        player.getScore().addPoints(50);
    }
}

    @Override
    public String getSymbol() {
        return "E";
    }

    @Override
    public String getLabel() {
        return "Saída";
    }

    @Override
    public void activateEffect(Player player, Game game) {
        game.finishAtExit(player);
    }
}