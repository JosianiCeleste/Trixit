package Trixit;

public abstract class Tile {
    private final int row;
    private final int column;

    protected Tile(int row, int column) {
        this.row = row;
        this.column = column;
    }

    public int getRow() {
        return row;
    }

    public int getColumn() {
        return column;
    }

    public abstract String getSymbol();

    public abstract String getLabel();

    /**
     * Chamado pelo Game quando um jogador termina o movimento nesta casa.
     * O efeito só é aplicado uma vez por jogador em cada nível; as casas
     * limitam-se a definir o que acontece em applyEffect().
     */
    public final void activateEffect(Player player, Game game) {
        if (player.activate(this)) {
            applyEffect(player, game);
        }
    }

    /** Efeito próprio de cada tipo de casa. */
    protected abstract void applyEffect(Player player, Game game);
}
