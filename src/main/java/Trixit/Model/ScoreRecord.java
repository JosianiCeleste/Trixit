package Trixit.Model;

/**
 * Armazena o histórico de pontuações de um jogador ao longo das partidas.
 * <p>
 * Regista a pontuação acumulada, o valor mais elevado dessa pontuação
 * e a melhor pontuação obtida numa única partida.
 */
public class ScoreRecord {
    /** Soma das pontuações obtidas em todas as partidas registadas. */
    private int cumulativeScore;

    /** Valor máximo alguma vez atingido na pontuação acumulada. */
    private int highestCumulativeScore;

    /** Maior pontuação obtida numa única partida. */
    private int highScore;

    /**
     * Obtém a pontuação acumulada do jogador.
     *
     * @return total de pontos acumulados
     */
    public int getCumulativeScore() {
        return cumulativeScore;
    }

    /**
     * Obtém o valor mais elevado já atingido na pontuação acumulada.
     *
     * @return maior pontuação acumulada registada
     */
    public int getHighestCumulativeScore() {
        return highestCumulativeScore;
    }

    /**
     * Obtém a maior pontuação alcançada numa única partida.
     *
     * @return melhor pontuação numa partida
     */
    public int getHighScore() {
        return highScore;
    }

    /**
     * Regista os resultados de uma partida, atualizando a pontuação
     * acumulada e os respetivos valores máximos.
     *
     * @param score pontuação obtida na partida concluída
     */
    public void recordMatch(Score score) {
        int points = score.getMatchTotal();

        cumulativeScore += points;
        highestCumulativeScore = Math.max(highestCumulativeScore, cumulativeScore);
        highScore = Math.max(highScore, points);
    }
}