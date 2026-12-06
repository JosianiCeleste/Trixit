package Trixit.Model;

import java.util.Comparator;

/** Representa um jogador controlado pelo computador. */
public class ComputerPlayer extends Player {

    /** Inicializa o jogador automático com o nome indicado. */
    public ComputerPlayer(String name) {
        super(name);
    }

    /** Escolhe a jogada que permite aproximar-se da saída. */
    public Tile chooseMove(Game game) {
        if (game.getActiveTurn() == null || game.getCurrentPlayer() != this) {
            return null;
        }

        return game.getAvailableMoves().stream()
                .min(Comparator.comparingInt(tile -> game.distanceToExit(tile, this)))
                .orElse(null);
    }
}