package Trixit.Model;
/** Classes importadas */

import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/** Classe que gere o funcionamento, as regras e o estado atual do jogo. */
public class Game {
    public static final int MEDIUM_UNLOCK_POINTS = 110;
    public static final int HARD_UNLOCK_POINTS = 260;

    private static final List<DifficultyLevel> LEVELS = List.of(
            new DifficultyLevel(0, 3, 5),
            new DifficultyLevel(MEDIUM_UNLOCK_POINTS, 4, 6),
            new DifficultyLevel(HARD_UNLOCK_POINTS, 5, 7)
    );

    private final Dice dice = new Dice();
    private final List<Player> players;
    private final Set<Player> advance = new HashSet<>();
    private final Set<Player> reroll = new HashSet<>();
    private final Set<Player> shields = new HashSet<>();

    private Board board;
    private DifficultyLevel level;
    private Turn activeTurn;
    private Player winner;
    private int levelNumber;
    private int dieValue;
    private Card revealedCard;
    private AttackCard pendingAttack;

    /** Cria uma partida com dois jogadores diferentes. */
    public Game(Player first, Player second) {
        if (first == second) {
            throw new IllegalArgumentException("Escolhe dois jogadores diferentes.");
        }
        players = List.of(first, second);
    }
    /** Inicia o jogo. */
    public void startGame() {
        startLevel(1);
    }

    private void startLevel(int number) {
        levelNumber = number;
        level = LEVELS.get(number - 1);
        board = new Board(level);

        advance.clear();
        reroll.clear();
        shields.clear();

        winner = null;
        revealedCard = null;
        pendingAttack = null;
        dieValue = 0;

        for (Player player : players) {
            player.startLevel(board.getStartTile());
        }

        activeTurn = new Turn(players.get(0));
    }

    /** Devolve o tabuleiro atual. */
    public Board getBoard() {
        return board;
    }

    /** Devolve o nível de dificuldade atual. */
    public DifficultyLevel getLevel() {
        return level;
    }

    /** Devolve o número do nível atual. */
    public int getLevelNumber() {
        return levelNumber;
    }

    /** Devolve os jogadores da partida. */
    public List<Player> getPlayers() {
        return players;
    }

    /** Devolve o turno atual. */
    public Turn getActiveTurn() {
        return activeTurn;
    }
    /** Devolve o jogador que está a jogar. */
    public Player getCurrentPlayer() {
        return activeTurn.getCurrentPlayer();
    }
    /** Devolve o oponente do jogador atual. */
    public Player getOpponent() {
        return players.get(0) == getCurrentPlayer() ? players.get(1) : players.get(0);
    }
    /** Devolve o vencedor da partida. */
    public Player getWinner() {
        return winner;
    }

    /** Devolve a carta atualmente revelada. */
    public Card getRevealedCard() {
        return revealedCard;
    }

    /** Devolve o ataque pendente. */
    public AttackCard getPendingAttack() {
        return pendingAttack;
    }
    /** Verifica se o jogo terminou. */
    public boolean isFinished() {
        return winner != null;
    }

    /** Verifica se o jogador pode lançar o dado. */
    public boolean canRoll() {
        return activeTurn != null
                && !activeTurn.isDiceRolled()
                && !getCurrentPlayer().isSkipping()
                && revealedCard == null
                && pendingAttack == null;
    }

    /** Lança o dado e aplica os possíveis bónus. */
    public int rollDice() {
        if (!canRoll()) {
            throw new IllegalStateException("Não podes lançar o dado agora.");
        }

        Player current = getCurrentPlayer();
        dieValue = dice.roll();

        if (reroll.remove(current)) {
            dieValue = dice.roll();
        }

        int bonus = advance.remove(current) ? 2 : 0;
        activeTurn.roll(dieValue + bonus);
        return dieValue;
    }


    private Map<Tile, List<Tile>> availablePaths() {
        if (activeTurn == null || activeTurn.getMovesRemaining() == 0
                || pendingAttack != null || revealedCard != null) {
            return Map.of();
        }

        Player current = getCurrentPlayer();
        Map<Tile, List<Tile>> paths = board.pathsFrom(
                current.getPosition(), current, activeTurn.getMovesRemaining());

        // A saída exige o número exato no dado, incluindo os 2 ‘steps’ da carta avanço se for usada.
        List<Tile> exitPath = paths.get(board.getExitTile());
        if (exitPath != null && exitPath.size() != dieValue
                && exitPath.size() != activeTurn.getMovesRemaining()) {
            paths.remove(board.getExitTile());
        }

        return paths;
    }
    /** Devolve as casas para onde o jogador se pode mover. */
    public List<Tile> getAvailableMoves() {
        return List.copyOf(availablePaths().keySet());
    }

    /** Caminhar casa a casa até ao destino, ou lista vazia se o destino for inválido.*/
    public List<Tile> getPathTo(Tile destination) {
        List<Tile> path = availablePaths().get(destination);
        return path == null ? List.of() : List.copyOf(path);
    }
    /** Move o jogador para a casa escolhida. */
    public boolean move(Tile destination) {
        List<Tile> path = availablePaths().get(destination);
        if (path == null) {
            return false;
        }

        Player current = getCurrentPlayer();
        current.walk(path);
        activeTurn.spendMovement();
        destination.activateEffect(current, this);
        finishMovement();
        return true;
    }

    /** Verifica se o movimento terminou e, se necessário, termina o turno. */
    public void finishMovement() {
        if (activeTurn != null && activeTurn.isDiceRolled()
                && activeTurn.getMovesRemaining() == 0
                && revealedCard == null && pendingAttack == null) {
            endTurn();
        }
    }

    void reveal(Card card) {
        revealedCard = card;
    }

    /** Guarda a carta revelada na mão do jogador. */
    public boolean saveRevealedCard() {
        if (revealedCard == null || !getCurrentPlayer().receiveCard(revealedCard)) {
            return false;
        }

        revealedCard = null;
        finishMovement();
        return true;
    }

    /** O jogador recusa a carta revelada (não a guarda nem a joga). */
    public boolean discardRevealedCard() {
        if (revealedCard == null) {
            return false;
        }

        revealedCard = null;
        finishMovement();
        return true;
    }

    /** Descarta uma carta para ficar com a carta revelada. */
    public boolean swapRevealedCard(Card replaced) {
        Player current = getCurrentPlayer();

        if (revealedCard == null || !current.removeCard(replaced)) {
            return false;
        }

        current.receiveCard(revealedCard);
        revealedCard = null;
        finishMovement();
        return true;
    }

    /** Verifica se o jogador pode utilizar uma carta guardada. */
    public boolean canUseSavedCard() {
        return canRoll() && !activeTurn.isVoluntaryCardUsed();
    }

    /** Utiliza uma carta e aplica o respetivo efeito. */
    public boolean useCard(Card card) {
        if (card == null || activeTurn == null || pendingAttack != null) {
            return false;
        }

        if (card == revealedCard) {
            revealedCard = null;
        } else {
            if (!canUseSavedCard() || !getCurrentPlayer().removeCard(card)) {
                return false;
            }
            activeTurn.useVoluntaryCard();
        }

        if (card instanceof AttackCard attack) {
            pendingAttack = attack;
        } else {
            card.executeEffect(getCurrentPlayer(), getOpponent(), this);
            finishMovement();
        }

        return true;
    }

    /** Processa a resposta do adversário a um ataque. */
    public void respondToAttack(HelpCard protection) {
        if (pendingAttack == null) {
            return;
        }

        Player opponent = getOpponent();

        if (protection != null && (protection.getType() != HelpType.SHIELD
                || !opponent.getHand().contains(protection))) {
            throw new IllegalArgumentException("Escolhe um escudo guardado pelo adversário.");
        }

        if (!shields.remove(opponent)) {
            if (protection != null && opponent.removeCard(protection)) {
                opponent.getScore().add(10);
            } else {
                pendingAttack.executeEffect(getCurrentPlayer(), opponent, this);
            }
        }

        pendingAttack = null;
        finishMovement();
    }

    /** Procura uma carta de escudo na mão do adversário. */
    public HelpCard findDefensiveCard() {
        if (pendingAttack == null || shields.contains(getOpponent())) {
            return null;
        }

        for (Card card : getOpponent().getHand()) {
            if (card instanceof HelpCard help && help.getType() == HelpType.SHIELD) {
                return help;
            }
        }

        return null;
    }

    void addAdvance(Player player) {
        advance.add(player);
    }

    void addReroll(Player player) {
        reroll.add(player);
    }

    void armShield(Player player) {
        shields.add(player);
    }

    /** Bloqueia uma passagem para o jogador indicado. */
    void blockPassageFor(Player player) {
        Tile origin = player.getPosition();
        Tile target = board.getNeighbours(origin).stream()
                .filter(tile -> board.canMove(origin, tile, player))
                .min(Comparator.comparingInt(tile -> distanceToExit(tile, null)))
                .orElse(null);

        if (target != null) {
            board.blockPassage(origin, target, player);
        }
    }

    /** Calcula a distância entre uma casa e a saída. */
    public int distanceToExit(Tile tile, Player player) {
        if (tile == board.getExitTile()) {
            return 0;
        }

        List<Tile> path = board.pathsFrom(tile, player, board.getTiles().size())
                .get(board.getExitTile());

        return path == null ? Integer.MAX_VALUE : path.size();
    }

    /** Verifica se o jogador pode passar a sua vez. */
    public boolean canPass() {
        return activeTurn != null && revealedCard == null && pendingAttack == null
                && (getCurrentPlayer().isSkipping()
                || activeTurn.isDiceRolled() && getAvailableMoves().isEmpty());
    }

    /** Termina o turno atual e passa a vez ao adversário. */
    public void endTurn() {
        if (activeTurn == null || revealedCard != null || pendingAttack != null
                || (!activeTurn.isDiceRolled() && !getCurrentPlayer().isSkipping())) {
            return;
        }

        Player next = getOpponent();
        board.clearBlock(getCurrentPlayer());
        getCurrentPlayer().setSkipNextTurn(false);
        activeTurn = new Turn(next);
    }

    void finishAtExit(Player player) {
        player.getScore().add(50);
        finishGame(player);
    }

    private void finishGame(Player winner) {
        this.winner = winner;

        for (Player player : players) {
            player.getScoreRecord().recordMatch(player.getScore());
        }

        activeTurn = null;
    }

    /** Devolve o próximo nível disponível. */
    public DifficultyLevel getNextLevel() {
        return levelNumber > 0 && levelNumber < LEVELS.size()
                ? LEVELS.get(levelNumber) : null;
    }

    /** Verifica se o jogador tem pontos suficientes para avançar de nível. */
    public boolean canAdvanceLevel(Player player) {
        DifficultyLevel next = getNextLevel();

        return isFinished() && next != null
                && players.contains(player)
                && player.getScoreRecord().getHighestCumulativeScore()
                >= next.getUnlockPoints();
    }

    /** Verifica se algum jogador humano pode avançar de nível. */
    public boolean canAdvanceLevel() {
        return players.stream()
                .filter(player -> !(player instanceof ComputerPlayer))
                .anyMatch(this::canAdvanceLevel);
    }

    /** Avança para o nível seguinte, se estiver desbloqueado. */
    public boolean advanceLevel() {
        if (!canAdvanceLevel()) {
            return false;
        }

        startLevel(levelNumber + 1);
        return true;
    }

    /** Reinicia o nível atual. */
    public boolean replayLevel() {
        if (!isFinished()) {
            return false;
        }

        startLevel(levelNumber);
        return true;
    }
}