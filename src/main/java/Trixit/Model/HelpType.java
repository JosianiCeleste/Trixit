package Trixit.Model;

/** Define os tipos de cartas de ajuda disponíveis. */
public enum HelpType {
    ADVANCE("Avanço", "+2 passos num lançamento."),
    REROLL("Relançar", "Lança duas vezes e fica com o segundo valor."),
    SHIELD("Escudo", "Protege de um ataque."),
    POINTS("Bónus", "Recebe 10 pontos.");

    private final String name;
    private final String description;

    /** Cria um tipo de ajuda com o respetivo nome e descrição. */
    HelpType(String name, String description) {
        this.name = name;
        this.description = description;
    }

    /** Devolve o nome da ajuda. */
    public String getName() {
        return name;
    }

    /** Devolve a descrição da ajuda. */
    public String getDescription() {
        return description;
    }
}