package Trixit.Model;

/**
 * Representa uma casa especial com uma armadilha.
 * <p>
 * Quando ativada pela primeira vez por um jogador, retira-lhe
 * 5 pontos da pontuação atual.
 */
public class TrapTile extends Tile {
    /**
     * Cria uma casa de armadilha nas coordenadas indicadas.
     *
     * @param row linha onde se encontra a casa
     * @param column coluna onde se encontra a casa
     */
    public TrapTile(int row, int column) {
        super(row, column);
    }

    /**
     * Obtém o símbolo utilizado para representar a armadilha.
     *
     * @return símbolo da armadilha
     */
    @Override
    public String getSymbol() {
        return "!";
    }

    /**
     * Obtém a designação da casa.
     *
     * @return texto "Armadilha"
     */
    @Override
    public String getLabel() {
        return "Armadilha";
    }

    /**
     * Aplica o efeito da armadilha, retirando 5 pontos
     * à pontuação do jogador.
     *
     * @param player jogador que ativou a casa
     * @param game instância do jogo
     */
    @Override
    protected void applyEffect(Player player, Game game) {
        player.getScore().subtract(5);
    }
}
