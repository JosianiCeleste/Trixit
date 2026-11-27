package Trixit;

public enum HelpType {
    ADVANCE("Extra advance", "Move forward two spaces."),
    REROLL("Reroll", "Roll the dice again."),
    SHIELD("Shield", "You're protected! Cancel the next attack."),
    POINTS("Bonus points", "You gained ten points.");

    private final String name;
    private final String description;

    HelpType(String name, String description) {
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
