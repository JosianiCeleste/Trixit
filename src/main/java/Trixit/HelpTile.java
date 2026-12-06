package Trixit;

import java.util.concurrent.ThreadLocalRandom;

public class HelpTile extends Tile {
    public HelpTile(int row, int column) {
        super(row, column);
    }
    @Override
    protected void applyEffect(Player player) {
        player.addCard(HelpCard.random());
    }
}

    @Override
    public String getSymbol() {
        return "+";
    }

    @Override
    public String getLabel() {
        return "Ajuda";
    }

    @Override
    public void activateEffect(Player player, Game game) {
        HelpType[] types = HelpType.values();
        int index = ThreadLocalRandom.current().nextInt(types.length);
        game.reveal(new HelpCard(types[index]));
    }
}