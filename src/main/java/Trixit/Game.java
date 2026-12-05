package Trixit;

import java.util.List;
import java.util.ArrayDeque;
import java.util.Map;
import java.util.Queue;
import java.util.TreeMap;

public class Game {
    private Board board;
    private Dice dice;
    private DifficultyLevel level;
    private List<Player>player;
    private Player currentPlayer;
    private boolean finished;
    private GameMode gameMode;

    private int rollResult;
    private Player winner;

    public void start(Player first, Player second) {
        board = new Board();
        dice = new Dice();
        player = List.of(first, second);

        for (Player participant : player) {
            participant.setPosition(0);
            participant.getHand().clear();
            participant.getScore().setCurrentPoints(0);
        }

        currentPlayer = first;
        finished = false;
        winner = null;
        rollResult = 0;
    }

    public int rollDice() {
        if (finished || rollResult != 0) {
            throw new IllegalStateException("Já não podes lançar o dado neste turno.");
        }

        rollResult = dice.roll();
        return rollResult;
    }

    public List<Integer> getAvailableMoves() {
        if (finished || rollResult == 0) {
            return List.of();
        }

        int start = currentPlayer.getPosition();
        Map<Integer, Integer> distances = new TreeMap<>();
        Queue<Integer> pending = new ArrayDeque<>();

        distances.put(start, 0);
        pending.add(start);

        while (!pending.isEmpty()) {
            int position = pending.remove();
            int distance = distances.get(position);

            if (distance == rollResult || board.getTileAt(position) instanceof ExitTile) {
                continue;
            }

            for (int neighbour : board.getNeighbours(position)) {
                if (!distances.containsKey(neighbour)) {
                    distances.put(neighbour, distance + 1);
                    pending.add(neighbour);
                }
            }
        }

        distances.remove(start);

        // a saída só conta se o dado for exatamente a distância
        distances.entrySet().removeIf(e ->
                board.getTileAt(e.getKey()) instanceof ExitTile && e.getValue() != rollResult);


        return List.copyOf(distances.keySet());
    }
    public void skipTurn() {
        rollResult = 0;
        switchPlayer();
    }

    private void switchPlayer() {
        currentPlayer = currentPlayer == player.get(0) ? player.get(1) : player.get(0);
    }

    public boolean moveTo(int destination) {
        if (!getAvailableMoves().contains(destination)) {
            return false;
        }

        currentPlayer.setPosition(destination);
        rollResult = 0;

        Tile landedTile = board.getTileAt(destination);
        Score score = currentPlayer.getScore();

        if (landedTile instanceof ExitTile) {
            score.addPoints(50);
            winner = currentPlayer;
            finished = true;
            return true;
        }

//        if (landedTile instanceof StarTile) {
//            score.addPoints(10);
//        } else if (landedTile instanceof TrapTile) {
//            score.addPoints(-5);
//        }
        landedTile.activateEffect(currentPlayer);
        switchPlayer();
        return true;
    }

    public Player getWinner() {
        return winner;
    }

    //region Getters e Setters
    public Board getBoard() {
        return board;
    }

    public void setBoard(Board board) {
        this.board = board;
    }

    public Dice getDice() {
        return dice;
    }

    public void setDice(Dice dice) {
        this.dice = dice;
    }

    public DifficultyLevel getLevel() {
        return level;
    }

    public void setLevel(DifficultyLevel level) {
        this.level = level;
    }

    public List<Player> getPlayer() {
        return player;
    }

    public void setPlayer(List<Player> player) {
        this.player = player;
    }

    public Player getCurrentPlayer() {
        return currentPlayer;
    }

    public void setCurrentPlayer(Player currentPlayer) {
        this.currentPlayer = currentPlayer;
    }

    public boolean isFinished() {
        return finished;
    }

    public void setFinished(boolean finished) {
        this.finished = finished;
    }
    //endregion
}

