package Trixit.Model;

/** Representa uma casa de ajuda no tabuleiro. */
public class HelpTile extends Tile {
    /** Cria uma casa de ajuda nas coordenadas indicadas. */
    public HelpTile(int row, int column) {
        super(row, column);
    }

    /** Devolve o símbolo da casa. */
    @Override
    public String getSymbol() {
        return "+";
    }

    /** Devolve o nome da casa. */
    @Override
    public String getLabel() {
        return "Ajuda";
    }

    /** Revela uma carta de ajuda aleatória. */
    @Override
    protected void applyEffect(Player player, Game game) {
        game.reveal(HelpCard.random());
    }
}
