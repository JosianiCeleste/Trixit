package Trixit.Model;

/**
 * Representa uma casa normal do labirinto.
 * <p>
 * Esta casa funciona como um corredor e não provoca qualquer alteração
 * no estado do jogador quando é ativada.
 */
public class NormalTile extends Tile {
    /**
     * Cria uma casa normal nas coordenadas indicadas.
     *
     * @param row linha onde se encontra a casa
     * @param column coluna onde se encontra a casa
     */
    public NormalTile(int row, int column) {
        super(row, column);
    }

    /**
     * Obtém o símbolo utilizado para representar a casa.
     *
     * @return símbolo identificativo do corredor
     */
    @Override
    public String getSymbol() {
        return "·";
    }

    /**
     * Obtém a designação da casa.
     *
     * @return texto "Corredor"
     */
    @Override
    public String getLabel() {
        return "Corredor";
    }

    /**
     * Executa o efeito da casa normal.
     * <p>
     * Esta implementação não altera o estado do jogador.
     *
     * @param player jogador que ativou a casa
     * @param game instância do jogo
     */
    @Override
    protected void applyEffect(Player player, Game game) {
        // O corredor não altera o estado do jogador.
    }
}
