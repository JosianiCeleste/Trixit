package Trixit.Model;

/**
 * Gere a pontuação de um jogador durante uma partida.
 * <p>
 * Permite consultar, adicionar e retirar pontos, garantindo que
 * a pontuação nunca assume valores negativos.
 */
public class Score {
    /** Total de pontos obtidos na partida atual. */
    private int matchTotal;

    /**
     * Obtém a pontuação atual da partida.
     *
     * @return total de pontos
     */
    public int getMatchTotal() {
        return matchTotal;
    }

/**
 * Adiciona pontos à pontuação atual

 * @param points número de pontos a adicionar
 * A pontuação nunca pode ficar abaixo de zero. */
    public void add(int points) {
        matchTotal = Math.max(0, matchTotal + points);
    }

    /**
     * Retira pontos à pontuação atual
     *
     * @param points número de pontos a retirar
     */
    public void subtract(int points) {
        add(-points);
    }
}
