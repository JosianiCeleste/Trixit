package Trixit.Model;

/** Define os tipos de cartas de ataque. */
public enum AttackType {
    RETREAT("Recuo", "O adversário recua até duas casas."),
    SKIP("Perder a vez", "O adversário perde o próximo turno."),
    BLOCK("Bloqueio", "Bloqueia uma passagem no próximo turno do adversário."),
    STEAL("Roubo", "O adversário perde 5 pontos.");

    private final String name;
    private final String description;

    /** Cria um tipo de ataque com o respetivo nome e descrição. */
    AttackType(String name, String description) {
        this.name = name;
        this.description = description;
    }

    /** Devolve o nome do ataque. */
    public String getName() {
        return name;
    }

    /** Devolve a descrição do ataque. */
    public String getDescription() {
        return description;
    }
}