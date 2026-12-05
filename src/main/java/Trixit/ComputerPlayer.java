package Trixit;

import java.util.Comparator;

public class ComputerPlayer extends Player {
    public ComputerPlayer(String name) {
        super(name);
    }

    public Tile chooseMove(Game game) {
        if (game.getActiveTurn() == null || game.getCurrentPlayer() != this) {
            return null;
        }

        return game.getAvailableMoves().stream()
                .min(Comparator.comparingInt(tile -> game.distanceToExit(tile, this)))
                .orElse(null);
    }
}