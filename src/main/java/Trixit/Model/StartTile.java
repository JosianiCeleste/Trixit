package Trixit.Model;

/**
 * Representa a casa de entrada do labirinto, correspondente
 * à posição inicial dos jogadores.
 * <p>
 * A ativação desta casa não provoca qualquer alteração
 * no estado do jogador.
 */
public class StartTile extends Tile {
    /**
     * Cria a casa de entrada nas coordenadas indicadas.
     *
     * @param row linha onde se encontra a casa
     * @param column coluna onde se encontra a casa
     */
    public StartTile(int row, int column) {
        super(row, column);
    }

    /**
            * Obtém o símbolo utilizado para representar a entrada.
            *
            * @return símbolo "S"
            */
    @Override
    public String getSymbol() {
        return "S";
    }

    /**
     * Obtém a designação da casa.
     *
     * @return texto "Entrada"
     */
    @Override
    public String getLabel() {
        return "Entrada";
    }

    /**
     * Executa o efeito da casa de entrada.
     * <p>
     * Esta implementação não altera o estado do jogador.
     *
     * @param player jogador que ativou a casa
     * @param game instância do jogo
     */
    @Override
    protected void applyEffect(Player player, Game game) {
        // A entrada não altera o estado do jogador.
    }
}
