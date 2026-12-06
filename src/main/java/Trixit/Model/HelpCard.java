package Trixit.Model;

import java.util.concurrent.ThreadLocalRandom;

/** Representa uma carta de ajuda e os seus efeitos. */
public class HelpCard extends Card {
    private final HelpType type;

    /** Cria uma carta de ajuda do tipo indicado. */
    public HelpCard(HelpType type) {
        super(type.getName(), type.getDescription());
        this.type = type;
    }

    /** Gera uma carta de ajuda aleatória. */
    public static HelpCard random() {
        HelpType[] types = HelpType.values();
        return new HelpCard(types[ThreadLocalRandom.current().nextInt(types.length)]);
    }

    /** Devolve o tipo da carta. */
    public HelpType getType() {
        return type;
    }

    /** Aplica o efeito da carta ao jogador. */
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