package Trixit.Model;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Representa um jogador do Trixit, armazenando a sua identificação,
 * posição no tabuleiro, cartas, pontuação e informação relativa
 * aos seus movimentos.
 */
public class Player {
    /** Número máximo de cartas que um jogador pode guardar na mão. */
    public static final int MAX_CARDS = 3;

    /** Nome do jogador. */
    private final String name;

    /** Posição atual do jogador no tabuleiro. */
    private Tile position;

    /** Cartas atualmente guardadas pelo jogador. */
    private final List<Card> hand = new ArrayList<>();

    /** Pontuação obtida pelo jogador na partida atual. */
    private Score score = new Score();

    /** Registo das pontuações acumuladas pelo jogador. */
    private final ScoreRecord scoreRecord = new ScoreRecord();

    /** Indica se o jogador deve perder o próximo turno. */
    private boolean skipNextTurn;

    /** Histórico das casas percorridas pelo jogador. */
    private final List<Tile> path = new ArrayList<>();

    /** Conjunto de casas cujos efeitos já foram ativados pelo jogador. */
    private final Set<Tile> activatedTiles = new HashSet<>();

    /**
     * Cria um jogador com o nome indicado.
     * @param  name nome do jogador

     * @throws IllegalArgumentException se o nome for null ou estiver vazio
     */
    public Player(String name) {
        if (name == null || name.isBlank() || name.matches("\\d+")) {
            throw new IllegalArgumentException("Adicione um nome válido"
            );
        }

        this.name = name;
    }

    /**
     * Obtém o nome do jogador.
     *
     * @return nome do jogador
     */
    public String getName() {
        return name;
    }

    /**
     * Obtém a posição atual do jogador no tabuleiro.
     *
     * @return casa onde o jogador se encontra
     */
    public Tile getPosition() {
        return position;
    }

    /**
     * Obtém a pontuação do jogador na partida atual.
     *
     * @return objeto que gere a pontuação da partida
     */
    public Score getScore() {
        return score;
    }

    /**
     * Obtém o registo de pontuações acumuladas do jogador.
     *
     * @return registo das pontuações do jogador
     */
    public ScoreRecord getScoreRecord() {
        return scoreRecord;
    }

    /**
     * Obtém uma cópia da lista de cartas guardadas pelo jogador.
     *
     * @return lista não modificável das cartas na mão do jogador
     */
    public List<Card> getHand() {
        return List.copyOf(hand);
    }

    /**
     * Adiciona uma carta à mão do jogador, caso exista espaço disponível.
     *
     * @param card carta a adicionar
     * @return true se a carta foi adicionada; false caso seja null
     *         ou o limite de cartas tenha sido atingido
     */
    public boolean receiveCard(Card card) {
        if (card == null || hand.size() >= MAX_CARDS) {
            return false;
        }
        hand.add(card);
        return true;
    }

    /**
     * Remove uma carta da mão do jogador.
     *
     * @param card carta a remover
     * @return true se a carta foi removida; false caso não estivesse na mão
     */
    boolean removeCard(Card card) {
        return hand.remove(card);
    }

    /**
     * Verifica se o jogador está impedido de jogar o próximo turno.
     *
     * @return true se o próximo turno estiver marcado para ser ignorado
     */
    boolean isSkipping() {
        return skipNextTurn;
    }

    /**
     * Define se o jogador deve ignorar o próximo turno.
     *
     * @param skip true para impedir o jogador de jogar no próximo turno;
     *             false para remover essa condição
     */
    void setSkipNextTurn(boolean skip) {
        skipNextTurn = skip;
    }

    /**
     * Indica se este jogador já ativou o efeito de uma casa no nível atual.

     * @param tile casa a verificar
     * @return {@code true} se o jogador já ativou o efeito dessa casa
     */
    boolean hasActivated(Tile tile) {
        return activatedTiles.contains(tile);
    }
    /**
     * Regista a ativação de uma casa pelo jogador.
     *
     * @param tile casa cuja ativação será registada
     * @return true se a casa ainda não tinha sido ativada;
     *         false se já constava do conjunto de casas ativadas
     */

    boolean activate(Tile tile) {
        return activatedTiles.add(tile);
    }

    /**
     * Prepara o jogador para iniciar um novo nível, reiniciando
     * a pontuação da partida, as cartas, o percurso e as casas ativadas.
     *
     * @param start casa inicial do nível
     */
    void startLevel(Tile start) {
        score = new Score();
        hand.clear();
        path.clear();
        activatedTiles.clear();
        skipNextTurn = false;
        walk(List.of(start));
    }

    /**
     * Regista as casas percorridas pelo jogador e atualiza
     * a sua posição para a última casa da lista recebida.
     *
     * @param steps lista de casas percorridas
     */
    void walk(List<Tile> steps) {
        path.addAll(steps);
        position = path.get(path.size() - 1);
    }

    /**
     * Faz o jogador recuar no percurso, regressando até duas posições
     * anteriores, sem ultrapassar a casa inicial.
     */
    void retreat() {
        int destination = Math.max(0, path.size() - 3);
        path.subList(destination + 1, path.size()).clear();
        position = path.get(destination);
    }
}