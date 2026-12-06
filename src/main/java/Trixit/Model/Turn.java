package Trixit.Model;

/**
 * Representa o turno de um jogador durante uma partida.
 * <p>
 * Guarda o jogador atual e controla a quantidade de movimentos
 * disponíveis, se o dado já foi lançado e se foi utilizada
 * uma carta voluntariamente durante o turno.
 */
public class Turn {
    /** Jogador a quem pertence o turno. */
    private final Player currentPlayer;

    /** Número de movimentos ainda disponíveis no turno. */
    private int movesRemaining;

    /** Indica se o dado já foi lançado neste turno. */
    private boolean diceRolled;


    /** Indica se foi utilizada uma carta voluntariamente no turno. */
    private boolean voluntaryCardUsed;


    /**
     * Cria um turno associado ao jogador indicado.
     *
     * @param currentPlayer jogador a quem pertence o turno
     */
    public Turn(Player currentPlayer) {
        this.currentPlayer = currentPlayer;
    }

    /**
     * Obtém o jogador associado ao turno.
     *
     * @return jogador atual
     */
    public Player getCurrentPlayer() {
        return currentPlayer;
    }

    /**
     * Obtém o número de movimentos ainda disponíveis.
     *
     * @return movimentos restantes
     */
    public int getMovesRemaining() {
        return movesRemaining;
    }

    /**
     * Verifica se o dado já foi lançado durante o turno.
     *
     * @return true se o dado já tiver sido lançado; false caso contrário
     */
    public boolean isDiceRolled() {
        return diceRolled;
    }

    /**
     * Verifica se já foi utilizada uma carta voluntariamente no turno.
     *
     * @return true se uma carta já tiver sido utilizada; false caso contrário
     */
    public boolean isVoluntaryCardUsed() {
        return voluntaryCardUsed;
    }

    /**
     * Regista o lançamento do dado e define o número de movimentos
     * disponíveis para o jogador.
     *
     * @param moves número de movimentos obtidos
     */
    void roll(int moves) {
        movesRemaining = moves;
        diceRolled = true;
    }

    /**
     * Define como zero o número de movimentos restantes,
     * terminando o movimento do jogador no turno.
     */
    void spendMovement() {
        movesRemaining = 0;
    }

    /**
     * Regista que foi utilizada uma carta voluntariamente
     * durante o turno.
     */
    void useVoluntaryCard() {
        voluntaryCardUsed = true;
    }
}