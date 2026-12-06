package Trixit.Model;

/** Representa a casa de saída do tabuleiro. */
public class ExitTile extends Tile {

    /** Cria a casa de saída nas coordenadas indicadas. */
    public ExitTile(int row, int column) {
        super(row, column);
    }

    /** Devolve o símbolo da casa. */
    @Override
    public String getSymbol() {
        return "E";
    }

    /** Devolve o nome da casa. */
    @Override
    public String getLabel() {
        return "Saída";
    }

    /** Finaliza o jogo quando o jogador alcança a saída. */
    @Override
    protected void applyEffect(Player player, Game game) {
        game.finishAtExit(player);
    }
}
