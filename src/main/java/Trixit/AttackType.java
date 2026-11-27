package Trixit;

public enum AttackType {
    RETREAT("Retreat", "Move back two spaces."),
    SKIP("Lose a turn", "You lose your next turn."),
    BLOCK("Blocked", "You'll have to find another way through."),
    STEAL("Steal points", "You lost five points.");
    private final String name;
    private final String description;

    AttackType(String name, String description) {
        this.name = name;
        this.description = description;
    }

    //region Getters
    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }
    //endregion
}
