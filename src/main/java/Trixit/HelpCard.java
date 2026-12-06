package Trixit;

import java.util.concurrent.ThreadLocalRandom;

public class HelpCard extends Card {
    private final HelpType type;

    public HelpCard(HelpType type) {
        super(type.getName(), type.getDescription());
        this.type = type;
    }

    /** Carta de ajuda de um tipo sorteado. Novos valores do enum passam a poder sair sozinhos. */
    public static HelpCard random() {
        HelpType[] types = HelpType.values();
        return new HelpCard(types[ThreadLocalRandom.current().nextInt(types.length)]);
    }

    public HelpType getType() {
        return type;
    }

    @Override
    public void executeEffect(Player user, Player opponent, Game game) {
        user.getScore().add(10);

        switch (type) {
            case ADVANCE -> game.addAdvance(user);
            case REROLL -> game.addReroll(user);
            case SHIELD -> game.armShield(user);
            case POINTS -> {
                // Os 10 pontos já foram somados acima.
            }
        }
    }
}