package Trixit;

import java.util.concurrent.ThreadLocalRandom;

public class AttackTile extends Tile {
    public AttackTile(int row, int column) {
        super(row, column);
    }

    @Override
    public String getSymbol() {
        return "⚔";
    }

    @Override
    public String getLabel() {
        return "Ataque";
    }

    @Override
    public void activateEffect(Player player, Game game) {
        AttackType[] types = AttackType.values();
        int index = ThreadLocalRandom.current().nextInt(types.length);
        game.reveal(new AttackCard(types[index]));
    }
}