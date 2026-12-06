package Trixit;

public enum HelpType {
    ADVANCE("Avanço", "+2 passos num lançamento."),
    REROLL("Relançar", "Lança duas vezes e fica com o segundo valor."),
    SHIELD("Escudo", "Protege de um ataque."),
    POINTS("Bónus", "Recebe 10 pontos.");

    private final String name;
    private final String description;

    HelpType(String name, String description) {
        this.name = name;
        this.description = description;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }
}