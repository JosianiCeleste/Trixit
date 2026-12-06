package Trixit.Model;

/**
 * Classe abstrata que representa uma casa do tabuleiro do Trixit.
 * <p>
 * Define a posição de cada casa e os métodos que as subclasses
 * devem implementar para identificar e executar os respetivos efeitos.
 */
public abstract class Tile {
    /** Índice da linha onde a casa se encontra. */
    private final int row;

    /** Índice da coluna onde a casa se encontra. */
    private final int column;

    /**
     * Inicializa uma casa nas coordenadas indicadas.
     *
     * @param row linha da casa
     * @param column coluna da casa
     */
    protected Tile(int row, int column) {
        this.row = row;
        this.column = column;
    }

    /**
     * Obtém a linha onde a casa se encontra.
     *
     * @return índice da linha
     */
    public int getRow() {
        return row;
    }

    /**
     * Obtém a coluna onde a casa se encontra.
     *
     * @return índice da coluna
     */
    public int getColumn() {
        return column;
    }

    /**
     * Obtém o símbolo que identifica visualmente a casa.
     *
     * @return símbolo correspondente ao tipo de casa
     */
    public abstract String getSymbol();

    /**
     * Obtém a designação textual da casa.
     *
     * @return nome ou descrição do tipo de casa
     */
    public abstract String getLabel();

    /**
     * Ativa o efeito da casa, garantindo que este só é executado
     * uma vez por jogador.
     *
     * @param player jogador que ativou a casa
     * @param game instância do jogo
     */
    public final void activateEffect(Player player, Game game) {
        if (player.activate(this)) {
            applyEffect(player, game);
        }
    }

    /**
     * Define o efeito específico da casa, a implementar pelas subclasses.
     *
     * @param player jogador que ativou a casa
     * @param game instância do jogo
     */
    protected abstract void applyEffect(Player player, Game game);
}
