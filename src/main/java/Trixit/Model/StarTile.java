package Trixit.Model;

/**
 * Representa uma casa especial com uma estrela.
 * <p>
 * Quando ativada pela primeira vez por um jogador, atribui-lhe
 * 10 pontos adicionais.
 */
public class StarTile extends Tile {
    /**
     * Cria uma casa de estrela nas coordenadas indicadas.
     *
     * @param row linha onde se encontra a casa
     * @param column coluna onde se encontra a casa
     */
    public StarTile(int row, int column) {
        super(row, column);
    }

    /**
     * Obtém o símbolo utilizado para representar a estrela.
     *
     * @return símbolo da estrela
     */
    @Override
    public String getSymbol() {
        return "★";
    }

    /**
     * Obtém a designação da casa.
     *
     * @return texto "Estrela"
     */
    @Override
    public String getLabel() {
        return "Estrela";
    }

    /**
     * Aplica o efeito da casa de estrela, adicionando 10 pontos
     * à pontuação do jogador.
     *
     * @param player jogador que ativou a casa
     * @param game instância do jogo
     */
    @Override
    protected void applyEffect(Player player, Game game) {
        player.getScore().add(10);
    }
}
