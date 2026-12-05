package Trixit;

public class AttackCard extends Card {
    private final AttackType type;

    public AttackCard(AttackType type) {
        super(type.getName(), type.getDescription());
        this.type = type;
    }

    public AttackType getType() {
        return type;
    }

    @Override
    public void executeEffect(Player user, Player opponent, Game game) {
        switch (type) {
            case RETREAT -> opponent.retreat();
            case SKIP -> opponent.setSkipNextTurn(true);
            case BLOCK -> game.blockPassageFor(opponent);
            case STEAL -> opponent.getScore().subtract(5);
        }
    }
}